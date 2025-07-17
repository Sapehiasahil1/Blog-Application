package com.example.BlogApplicationProject.api;

import com.example.BlogApplicationProject.entity.Comment;
import com.example.BlogApplicationProject.service.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentRestController {

    private final CommentService commentService;

    public CommentRestController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public ResponseEntity<List<Comment>> getAllComments() {
        List<Comment> comment = commentService.getAllComments();

        return new ResponseEntity<>(comment, HttpStatus.OK);
    }

    @GetMapping("/{commentId}")
    public ResponseEntity<Comment> getCommentById(@PathVariable int commentId) {
        Comment comment = commentService.getCommentById(commentId);

        return new ResponseEntity<>(comment, HttpStatus.FOUND);
    }

    @PostMapping("/{postId}")
    public ResponseEntity<Comment> createComment(@PathVariable int postId, @RequestBody Comment comment) {
        Comment newComment = commentService.addComment(comment, postId);

        return new ResponseEntity<>(newComment, HttpStatus.CREATED);
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable int commentId) {
        commentService.deleteCommentById(commentId);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<Comment> updateComment(@RequestBody Comment comment) {
        Comment newComment = commentService.editComment(comment.getId(), comment);

        return new ResponseEntity<>(newComment, HttpStatus.OK);
    }
}
