package com.example.BlogApplicationProject.api;

import com.example.BlogApplicationProject.entity.Post;
import com.example.BlogApplicationProject.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostRestController {

    private final PostService postService;

    public PostRestController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public ResponseEntity<Page<Post>> getAllPosts(@RequestParam(defaultValue = "publishedAt") String sortBy,
                                                  @RequestParam(defaultValue = "desc") String sortDir,
                                                  @RequestParam(defaultValue = "0") int pageNo,
                                                  @RequestParam(defaultValue = "10") int pageSize) {
        Page<Post> posts = postService.getAllPosts(sortBy, sortDir, pageNo, pageSize);

        return new ResponseEntity<>(posts,HttpStatus.OK);
    }

    @GetMapping("/{postId}")
    public ResponseEntity<Post> getPostById(@PathVariable int postId) {
        Post post = postService.getPostById(postId);

        return new ResponseEntity<>(post, HttpStatus.FOUND);
    }

    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody Post post, @RequestParam String tags) {
        Post newPost  = postService.addPost(post, tags);

        return new ResponseEntity<>(post, HttpStatus.CREATED);
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> deletePost(@PathVariable int postId) {
        postService.deletePost(postId);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<Post> updatePost(@RequestBody Post post, @RequestParam String tags) {
        Post newPost = postService.updatePost(post, tags);

        return new ResponseEntity<>(newPost, HttpStatus.OK);
    }

    @GetMapping("/filter")
    public ResponseEntity<Page<Post>> getPostsByFilter(@RequestParam(required = false) String keyword,
                                                       @RequestParam(required = false) List<String> author,
                                                       @RequestParam(required = false) List<Integer> tagIds,
                                                       @RequestParam(defaultValue = "publishedAt") String sortBy,
                                                       @RequestParam(defaultValue = "desc") String sortDir,
                                                       @RequestParam(defaultValue = "0") int pageNo,
                                                       @RequestParam(defaultValue = "10") int pageSize) {

        Page<Post> posts = postService.searchPostsByKeyword(keyword, sortBy, sortDir, pageNo, pageSize, author, tagIds);

        return new ResponseEntity<>(posts, HttpStatus.FOUND);
    }
}
