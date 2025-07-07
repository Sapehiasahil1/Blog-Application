package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Post;
import com.example.BlogApplicationProject.entity.Tag;
import com.example.BlogApplicationProject.repository.PostRepository;
import com.example.BlogApplicationProject.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final TagRepository tagRepository;

    @Autowired
    public PostServiceImpl(PostRepository postRepository, TagRepository tagRepository) {
        this.postRepository = postRepository;
        this.tagRepository = tagRepository;
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public Post addPost(Post post, List<Integer> tagIds) {
        Date today = new Date();

        post.setCreatedAt(today);
        post.setUpdatedAt(today);
        post.setPublished(true);
        post.setPublishedAt(today);

        List<Tag> tags = tagRepository.findAllById(tagIds);
        post.setTags(tags);

        return postRepository.save(post);
    }

    public Post getPostById(int postId) {
        return postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found with id " + postId));
    }

    public void deletePost(int postId) {
        postRepository.deleteById(postId);
    }

    public Post updatePost(Post post, List<Integer> tagIds) {
        Post existingPost = postRepository.findById(post.getId())
                .orElseThrow(()-> new RuntimeException("Post not found with id " + post.getId()));

        existingPost.setTitle(post.getTitle());
        existingPost.setExcerpt(post.getExcerpt().trim());
        existingPost.setContent(post.getContent().trim());
        existingPost.setAuthor(post.getAuthor());
        existingPost.setPublished(post.isPublished());
        existingPost.setUpdatedAt(new Date());

        List<Tag> tags = tagRepository.findAllById(tagIds);
        existingPost.setTags(tags);

        return postRepository.save(existingPost);
    }
}
