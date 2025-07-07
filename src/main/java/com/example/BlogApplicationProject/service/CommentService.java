package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Comment;

import java.util.List;

public interface CommentService {
    Comment addComment(Comment comment, int postId);
    List<Comment> getAllCommentsByPostId(int postId);
}
