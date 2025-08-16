package com.example.springdemo.service;

import com.example.springdemo.model.Comments;
import com.example.springdemo.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CommentService {
    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public List<Comments> getAllComments() {
        return commentRepository.findAllByOrderByCreatedAtDesc();
    }

    public Comments saveComment(Comments comment) {
        // 生成随机头像颜色
        if (comment.getAvatarColor() == null) {
            String[] colors = {"#ff6b6b", "#48dbfb", "#1dd1a1", "#feca57", "#5f27cd"};
            comment.setAvatarColor(colors[(int)(Math.random() * colors.length)]);
        }
        return commentRepository.save(comment);
    }
}