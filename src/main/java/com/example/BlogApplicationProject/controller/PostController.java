package com.example.BlogApplicationProject.controller;

import com.example.BlogApplicationProject.entity.Comment;
import com.example.BlogApplicationProject.entity.Post;
import com.example.BlogApplicationProject.service.PostService;
import com.example.BlogApplicationProject.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;
    private final TagService tagService;

    @Autowired
    public PostController(PostService postService, TagService tagService) {
        this.postService = postService;
        this.tagService = tagService;
    }

    @GetMapping
    public String homePage(Model model) {
        List<Post> posts = postService.getAllPosts();

        model.addAttribute("posts", posts);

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
        model.addAttribute("coment",new Comment());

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
    public String searchPosts(@RequestParam String keyword, Model model) {
        List<Post> posts = postService.searchPostsByKeyword(keyword);

        model.addAttribute("posts",posts);

        return "home-page";
    }
}
