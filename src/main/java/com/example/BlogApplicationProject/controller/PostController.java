package com.example.BlogApplicationProject.controller;

import com.example.BlogApplicationProject.entity.Comment;
import com.example.BlogApplicationProject.entity.Post;
import com.example.BlogApplicationProject.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public String homePage(@RequestParam(defaultValue = "publishedAt") String sortBy,
                           @RequestParam(required = false) String sortDir,
                           @RequestParam(defaultValue = "0") int pageNo,
                           @RequestParam(defaultValue = "10") int pageSize,
                           Model model) {
        Sort sort;
        if ("asc".equalsIgnoreCase(sortDir)) {
            sort = Sort.by(sortBy).ascending();
        } else if ("desc".equalsIgnoreCase(sortDir)) {
            sort = Sort.by(sortBy).descending();
        } else {
            sort = Sort.by("publishedAt").descending();
            sortDir = "";
        }
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<Post> posts = postService.getAllPosts(pageable);

        model.addAttribute("posts", posts);
        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", posts.getTotalPages());
        model.addAttribute("size", pageSize);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);

        return "home-page";
    }

    @GetMapping("/create-post")
    public String showCreatePostPage(Model model) {
        Post post = new Post();
        model.addAttribute("post", post);

        return "create-post";
    }

    @PostMapping
    public String createPost(@ModelAttribute("post") Post post,
                             @RequestParam("createdTags") String tags
    ) {
        postService.addPost(post, tags);

        return "redirect:/posts";
    }

    @GetMapping("/{postId}")
    public String showDetailPostPage(Model model, @PathVariable int postId) {
        Post post = postService.getPostById(postId);

        model.addAttribute("post", post);
        model.addAttribute("coment", new Comment());

        return "post-detail";
    }

    @GetMapping("/post-delete/{postId}")
    public String deletePost(Model model, @PathVariable int postId) {
        postService.deletePost(postId);

        return "redirect:/posts";
    }

    @GetMapping("/{postId}/edit-post")
    public String showEditPostPage(Model model, @PathVariable int postId) {
        Post post = postService.getPostById(postId);

        model.addAttribute("post", post);

        return "edit-post";
    }

    @PostMapping("/update-post")
    public String updatePost(@ModelAttribute Post post, @RequestParam String createdTags) {
        postService.updatePost(post, createdTags);

        return "redirect:/posts";
    }

    @GetMapping("/search")
    public String searchPosts(@RequestParam(defaultValue = "publishedAt") String sortBy,
                              @RequestParam(required = false) String sortDir,
                              @RequestParam(defaultValue = "0") int pageNo,
                              @RequestParam(defaultValue = "10") int pageSize,
                              @RequestParam String keyword,
                              Model model) {
        Sort sort;
        if ("asc".equalsIgnoreCase(sortDir)) {
            sort = Sort.by(sortBy).ascending();
        } else if ("desc".equalsIgnoreCase(sortDir)) {
            sort = Sort.by(sortBy).descending();
        } else {
            sort = Sort.by("publishedAt").descending();
            sortDir = "";
        }
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<Post> posts = postService.searchPostsByKeyword(keyword, pageable);

        model.addAttribute("keyword", keyword);
        model.addAttribute("posts", posts);
        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", posts.getTotalPages());
        model.addAttribute("size", pageSize);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);

        return "home-page";
    }
}
