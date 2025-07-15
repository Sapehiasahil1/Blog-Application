package com.example.BlogApplicationProject.controller;

import com.example.BlogApplicationProject.entity.Comment;
import com.example.BlogApplicationProject.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CommentController {

    private final CommentService commentService;

    @Autowired
    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/add-comment/{postId}")
    public String addComment(@ModelAttribute("coment")Comment comment, @PathVariable int postId) {
        commentService.addComment(comment, postId);

        return "redirect:/post-detail/" + postId;
    }

    @PostMapping("/delete-comment/{postId}/{commentId}")
    public String deleteComment(@PathVariable int postId, @PathVariable int commentId) {
        commentService.deleteCommentById(commentId);

        return "redirect:/post-detail/" + postId;
    }

    @GetMapping("/edit-comment/{commentId}")
    public String showEditCommentForm(@PathVariable int commentId, Model model) {
        Comment comment = commentService.getCommentById(commentId);

        model.addAttribute("coment", comment);
        return "edit-comment";
    }

    @PostMapping("/update-comment/{commentId}")
    public String updateComment(@PathVariable int commentId, @ModelAttribute("coment") Comment comment) {
        commentService.editComment(commentId, comment);

        return "redirect:/post-detail/" + commentService.getCommentById(commentId).getPost().getId();
    }
}
