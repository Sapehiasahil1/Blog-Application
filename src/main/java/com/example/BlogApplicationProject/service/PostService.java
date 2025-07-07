package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Post;

import java.util.List;

public interface PostService {
    List<Post> getAllPosts();
    Post addPost(Post post, List<Integer> tagIds);
    Post getPostById(int postId);
    void deletePost(int postId);
    Post updatePost(Post post, List<Integer> tagIds);

}
