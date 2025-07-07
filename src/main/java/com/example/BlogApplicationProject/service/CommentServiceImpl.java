package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Comment;
import com.example.BlogApplicationProject.entity.Post;
import com.example.BlogApplicationProject.repository.CommentRepository;
import com.example.BlogApplicationProject.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentServiceImpl(CommentRepository commentRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    public Comment addComment(Comment comment, int postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(()-> new RuntimeException("Post not found with id " + postId));

        comment.setPost(post);
        Date today = new Date();
        comment.setCreatedAt(today);
        comment.setUpdatedAt(today);

        return commentRepository.save(comment);
    }

    public List<Comment> getAllCommentsByPostId(int postId) {
        return commentRepository.findByPostId(postId);
    }

    public Comment getCommentById(int commentId) {
        return commentRepository.findById(commentId)
                .orElseThrow(()-> new RuntimeException("Comment not found with id " + commentId));
    }

    public void deleteCommentById(int commentId) {
        commentRepository.deleteById(commentId);
    }

    public Comment editComment(int commentId, Comment comment) {
        Comment existingComment = commentRepository.findById(commentId)
                .orElseThrow(()-> new RuntimeException("Comment not found with id "+ commentId));

        existingComment.setComment(comment.getComment());
        existingComment.setUpdatedAt(new Date());

        return commentRepository.save(existingComment);
    }
}
