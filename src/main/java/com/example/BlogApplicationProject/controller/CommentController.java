package com.example.BlogApplicationProject.controller;

import com.example.BlogApplicationProject.entity.Comment;
import com.example.BlogApplicationProject.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/posts")
public class CommentController {

    private final CommentService commentService;

    @Autowired
    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/{postId}/add-comment")
    public String addComment(@ModelAttribute("coment")Comment comment, @PathVariable int postId) {
        commentService.addComment(comment, postId);

        return "redirect:/posts/" + postId;
    }
}
