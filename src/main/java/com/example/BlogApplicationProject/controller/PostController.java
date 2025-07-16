package com.example.BlogApplicationProject.controller;

import com.example.BlogApplicationProject.entity.Comment;
import com.example.BlogApplicationProject.entity.Post;
import com.example.BlogApplicationProject.entity.Tag;
import com.example.BlogApplicationProject.entity.User;
import com.example.BlogApplicationProject.service.PostService;
import com.example.BlogApplicationProject.service.TagService;
import com.example.BlogApplicationProject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class PostController {

    private final PostService postService;
    private final TagService tagService;
    private final UserService userService;

    @Autowired
    public PostController(PostService postService, TagService tagService, UserService userService) {
        this.postService = postService;
        this.tagService = tagService;
        this.userService = userService;
    }

    @GetMapping
    public String homePage(@RequestParam(required = false) String keyword,
                           @RequestParam(required = false) List<String> author,
                           @RequestParam(required = false) List<Integer> tagIds,
                           @RequestParam(defaultValue = "publishedAt") String sortBy,
                           @RequestParam(defaultValue = "desc") String sortDir,
                           @RequestParam(defaultValue = "0") int pageNo,
                           @RequestParam(defaultValue = "10") int pageSize,
                           Model model) {
        Page<Post> posts = null;
        if(keyword != null) {
            posts = postService.searchPostsByKeyword(keyword, sortBy,
                    sortDir, pageNo, pageSize, author, tagIds);
        } else {
            posts = postService.getAllPosts(sortBy, sortDir, pageNo, pageSize, author, tagIds);
        }

        List<Tag> allTags = tagService.getAllTags();
        List<String> allAuthors = postService.getAllAuthors();

        model.addAttribute("keyword", keyword);
        model.addAttribute("author", author);
        model.addAttribute("tagIds", tagIds);
        model.addAttribute("allAuthors", allAuthors);
        model.addAttribute("allTags", allTags);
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
        List<User> users = userService.getAllUsers();

        model.addAttribute("post", post);
        model.addAttribute("users", users);
        return "create-post";
    }

    @PostMapping("/posts")
    public String createPost(@ModelAttribute("post") Post post,
                             @RequestParam("createdTags") String tags
    ) {
        postService.addPost(post, tags);

        return "redirect:/";
    }

    @GetMapping("/post-detail/{postId}")
    public String showDetailPostPage(Model model, @PathVariable int postId) {
        Post post = postService.getPostById(postId);
        boolean hasPermission = postService.checkPermission(postId);

        model.addAttribute("hasPermission", hasPermission);
        model.addAttribute("post", post);
        model.addAttribute("coment", new Comment());

        return "post-detail";
    }

    @GetMapping("/post-delete/{postId}")
    public String deletePost(Model model, @PathVariable int postId) {
        postService.deletePost(postId);

        return "redirect:/";
    }

    @GetMapping("/edit-post/{postId}")
    public String showEditPostPage(Model model, @PathVariable int postId) {
        Post post = postService.getPostById(postId);

        model.addAttribute("post", post);

        return "edit-post";
    }

    @PostMapping("/update-post")
    public String updatePost(@ModelAttribute Post post, @RequestParam String createdTags) {
        postService.updatePost(post, createdTags);

        return "redirect:/post-detail/" + post.getId();
    }
}
