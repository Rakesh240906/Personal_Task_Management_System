package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Comment;
import com.examly.springapp.repository.CommentRepository;

@Service
public class CommentServiceImpl implements CommentService{
    @Autowired
    private CommentRepository repo;

    public Comment getCommentById(Long id){
        return repo.findById(id).orElse(null);
    }
}
