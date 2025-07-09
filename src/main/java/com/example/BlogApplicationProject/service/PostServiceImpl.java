package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Post;
import com.example.BlogApplicationProject.entity.Tag;
import com.example.BlogApplicationProject.repository.PostRepository;
import com.example.BlogApplicationProject.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final TagRepository tagRepository;

    @Autowired
    public PostServiceImpl(PostRepository postRepository, TagRepository tagRepository) {
        this.postRepository = postRepository;
        this.tagRepository = tagRepository;
    }

    public Page<Post> getAllPosts(Pageable pageable) {
        return postRepository.findAll(pageable);
    }

    public Post addPost(Post post, String tags) {
        Date today = new Date();

        post.setCreatedAt(today);
        post.setUpdatedAt(today);
        post.setPublished(true);
        post.setPublishedAt(today);

        List<Tag> tagList = processTags(tags, today);
        post.setTags(tagList);

        return postRepository.save(post);
    }

    public Post getPostById(int postId) {
        return postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found with id " + postId));
    }

    public void deletePost(int postId) {
        postRepository.deleteById(postId);
    }

    public Post updatePost(Post post, String tags) {
        Post existingPost = postRepository.findById(post.getId())
                .orElseThrow(() -> new RuntimeException("Post not found with id " + post.getId()));

        Date today = new Date();
        existingPost.setTitle(post.getTitle());
        existingPost.setExcerpt(post.getExcerpt().trim());
        existingPost.setContent(post.getContent().trim());
        existingPost.setAuthor(post.getAuthor());
        existingPost.setPublished(post.isPublished());
        existingPost.setUpdatedAt(today);

        List<Tag> tagList = processTags(tags, today);
        existingPost.setTags(tagList);

        return postRepository.save(existingPost);
    }

    public Page<Post> searchPostsByKeyword(String keyword, Pageable pageable) {
        return postRepository.findPostsByKeyword(keyword,pageable);
    }

    private List<Tag> processTags(String tags, Date date) {
        if (tags == null || tags.isEmpty()) {
            return Collections.emptyList();
        }

        Set<String> tagNames = new HashSet<>();
        String[] tagArray = tags.split(",");

        for (String tag : tagArray) {
            String normalized = tag.trim().toLowerCase();
            if (!normalized.isEmpty()) {
                tagNames.add(normalized);
            }
        }

        List<Tag> existingTags = tagRepository.findByNameIn(tagNames);

        Map<String, Tag> tagMap = new HashMap<>();
        for (Tag tag : existingTags) {
            tagMap.put(tag.getName().toLowerCase(), tag);
        }

        List<Tag> finalTags = new ArrayList<>();
        for (String name : tagNames) {
            if (tagMap.containsKey(name)) {
                finalTags.add(tagMap.get(name));
            } else {
                finalTags.add(new Tag(name, date, date));
            }
        }

        return finalTags;
    }
}
