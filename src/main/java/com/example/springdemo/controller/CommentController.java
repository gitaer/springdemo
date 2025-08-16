package com.example.springdemo.controller;

import com.example.springdemo.model.Comments;
import com.example.springdemo.service.CommentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/comments")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public String getCommentsPage(Model model) {
        model.addAttribute("comment", new Comments());
        return "comments";
    }

    @GetMapping("/all")
    @ResponseBody
    public List<Comments> getAllComments() {
        return commentService.getAllComments();
    }

    @PostMapping
    @ResponseBody
    public Comments saveComment(@RequestBody Comments comment) {
        return commentService.saveComment(comment);
    }
}