package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.User;

public interface UserService {
    User saveUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
    User updateUser(Long id,User user);
    void deleteUser(Long id);
    Page<User> getUsersWithPagination(int page,int size);
    List<User> getUsersByRole(String role);
    User updateUserByRole(Long id,String role);
}
