package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PostService {
    Page<Post> getAllPosts(String sortBy, String sortDir, int pageNo, int pageSize);
    Page<Post> getAllPosts(String sortBy, String sortDir, int pageNo, int pageSize, List<String> author, List<Integer> tagIds);
    Post addPost(Post post, String tags);
    Post getPostById(int postId);
    void deletePost(int postId);
    Post updatePost(Post post, String tags);
    Page<Post> searchPostsByKeyword(String keyword,String sortBy, String sortDir, int pageNo, int pageSize, List<String> author, List<Integer> tagIds);
    Page<Post> getPosts(String keyword,String sortBy, String sortDir, int pageNo, int pageSize, List<String> author, List<Integer> tagIds);
    List<String> getAllAuthors();
    boolean checkPermission(int postId);
}
