package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository repo;

    public User saveUser(User user){
        return repo.save(user);
    }
    public List<User> getAllUsers(){
        return repo.findAll();
    }
    public User getUserById(Long id){
        return repo.findById(id).orElse(null);
    }
    public User updateUser(Long id,User user){
        User exsistingUser = repo.findById(id).orElse(null);
        if(exsistingUser == null){
            return null;
        }
        exsistingUser.setName(user.getName());
        exsistingUser.setEmail(user.getEmail());
        exsistingUser.setRole(user.getRole());
        return repo.save(exsistingUser);
    }

    public void deleteUser(Long id){
        repo.deleteById(id);
    }

    public Page<User> getUsersWithPagination(int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        return repo.findAll(pageable);
    }

    public List<User> getUsersByRole(String role){
        return repo.findByRole(role);
    }

    public User updateUserByRole(Long id, String role){
        if(!role.equals("ADMIN") && !role.equals("USER")){
            return null;
        }
        User user = repo.findById(id).orElse(null);
        if(user == null) return null;
        user.setRole(role);
        return repo.save(user);
    }
}

