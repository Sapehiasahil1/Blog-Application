package com.example.BlogApplicationProject.controller;

import com.example.BlogApplicationProject.entity.Post;
import com.example.BlogApplicationProject.entity.Tag;
import com.example.BlogApplicationProject.service.PostService;
import com.example.BlogApplicationProject.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class PostController {

    private final PostService postService;
    private final TagService tagService;

    @Autowired
    public PostController(PostService postService, TagService tagService) {
        this.postService = postService;
        this.tagService = tagService;
    }

    @GetMapping("/home")
    public String homePage(Model model) {
        List<Post> posts = postService.getAllPosts();

        model.addAttribute("posts", posts);

        return "home-page";
    }

    @GetMapping("/create-post")
    public String showCreatePostPage(Model model) {
        Post post = new Post();
        List<Integer> tagIds = new ArrayList<>();
        List<Tag> tags = tagService.getAllTags();

        model.addAttribute("post", post);
        model.addAttribute("tagIds", tagIds);
        model.addAttribute("tags", tags);

        return "create-post";
    }

    @PostMapping("/post")
    public String createPost(@ModelAttribute("post") Post post,
                             @RequestParam("tagIds") List<Integer> tagIds) {
        postService.addPost(post, tagIds);

        return "redirect:/home";
    }
}
