package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Comment;

import java.util.List;

public interface CommentService {
    Comment addComment(Comment comment, int postId);
    Comment getCommentById(int commentId);
    void deleteCommentById(int commentId);
    Comment editComment(int commentId, Comment comment);
    List<Comment> getAllComments();
}
