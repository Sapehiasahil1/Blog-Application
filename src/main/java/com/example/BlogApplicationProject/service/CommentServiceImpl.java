package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Comment;
import com.example.BlogApplicationProject.entity.Post;
import com.example.BlogApplicationProject.entity.User;
import com.example.BlogApplicationProject.exception.custom.ResourceNotFoundException;
import com.example.BlogApplicationProject.repository.CommentRepository;
import com.example.BlogApplicationProject.repository.PostRepository;
import com.example.BlogApplicationProject.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public CommentServiceImpl(CommentRepository commentRepository, PostRepository postRepository, UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    public Comment addComment(Comment comment, int postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id " + postId));

        Date today = new Date();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.isAuthenticated()
                && !authentication.getPrincipal().equals("anonymousUser")) {

            String email = authentication.getName();
            User user = userRepository.findByEmail(email);

            comment.setEmail(email);
            comment.setName(user.getUserName());
            comment.setUserComment(user);

        } else {
            comment.setUserComment(null);
        }

        comment.setPost(post);
        comment.setCreatedAt(today);
        comment.setUpdatedAt(today);

        return commentRepository.save(comment);
    }

    public Comment getCommentById(int commentId) {
        return commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with id " + commentId));
    }

    public void deleteCommentById(int commentId) {
        commentRepository.deleteById(commentId);
    }

    public Comment editComment(int commentId, Comment comment) {
        Comment existingComment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with id " + commentId));

        existingComment.setComment(comment.getComment());
        existingComment.setUpdatedAt(new Date());

        return commentRepository.save(existingComment);
    }
}
