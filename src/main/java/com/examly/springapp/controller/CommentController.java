package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Comment;
import com.examly.springapp.service.CommentService;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    @Autowired
    private CommentService service;

    @GetMapping("/{id}")
    public ResponseEntity<String> getCommentById(@PathVariable Long id){
        Comment comment = service.getCommentById(id);
        return ResponseEntity.status(HttpStatus.OK).body(comment == null ? 
        "Comment Not Found" : comment.getContent());
    }
}
