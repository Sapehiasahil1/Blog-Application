package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Post;
import com.example.BlogApplicationProject.entity.Tag;
import com.example.BlogApplicationProject.entity.User;
import com.example.BlogApplicationProject.exception.custom.ResourceNotFoundException;
import com.example.BlogApplicationProject.repository.PostRepository;
import com.example.BlogApplicationProject.repository.TagRepository;
import com.example.BlogApplicationProject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final TagRepository tagRepository;
    private final UserRepository userRepository;

    @Autowired
    public PostServiceImpl(PostRepository postRepository, TagRepository tagRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.tagRepository = tagRepository;
        this.userRepository = userRepository;
    }

    public Page<Post> getAllPosts(String sortBy, String sortDir, int pageNo, int pageSize) {
        Sort sort = "asc".equalsIgnoreCase(sortDir)
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        return postRepository.findAll(pageable);
    }

    public Page<Post> getAllPosts(String sortBy, String sortDir, int pageNo, int pageSize,
                                  List<String> authors, List<Integer> tagIds) {
        Sort sort = "asc".equalsIgnoreCase(sortDir)
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        List<Tag> allTags = Collections.emptyList();
        if (tagIds != null && !tagIds.isEmpty()) {
            allTags = tagRepository.findAllById(tagIds);
        }

        boolean hasAuthors = authors != null && !authors.isEmpty();
        boolean hasTags = !allTags.isEmpty();

        if (hasAuthors && hasTags) {
            return postRepository.findPostsByTagsAndAuthors(allTags, authors, pageable);
        } else if (hasAuthors) {
            return postRepository.findPostsByAuthors(authors, pageable);
        } else if (hasTags) {
            return postRepository.findPostsByTags(allTags, pageable);
        }

        return postRepository.findAll(pageable);
    }

    public Post addPost(Post post, String tags) {
        Date today = new Date();

        post.setCreatedAt(today);
        post.setUpdatedAt(today);
        post.setPublished(true);
        post.setPublishedAt(today);

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email);

        post.setUserPost(user);
        if(post.getAuthor() == null) {
            post.setAuthor(user.getUserName());
        }

        List<Tag> tagList = processTags(tags, today);
        post.setTags(tagList);

        return postRepository.save(post);
    }

    public Post getPostById(int postId) {
        return postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id " + postId));
    }

    public void deletePost(int postId) {
        postRepository.deleteById(postId);
    }

    public Post updatePost(Post post, String tags) {
        Post existingPost = postRepository.findById(post.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id " + post.getId()));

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

    public Page<Post> searchPostsByKeyword(String keyword,String sortBy, String sortDir, int pageNo, int pageSize, List<String> authors, List<Integer> tagIds) {
        Sort sort;
        if ("asc".equalsIgnoreCase(sortDir)) {
            sort = Sort.by(sortBy).ascending();
        } else {
            sort = Sort.by(sortBy).descending();
        }
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        List<Tag> allTags = Collections.emptyList();
        if (tagIds != null && !tagIds.isEmpty()) {
            allTags = tagRepository.findAllById(tagIds);
        }

        boolean hasAuthors = authors != null && !authors.isEmpty();
        boolean hasTags = !allTags.isEmpty();

        if(hasAuthors && hasTags) {
            return postRepository.findPostsByKeywordAndTagsAndAuthors(keyword, allTags, authors, pageable);
        } else if(hasAuthors) {
            return postRepository.findPostsByKeywordAndAuthors(keyword, authors, pageable);
        } else if(hasTags) {
            return postRepository.findPostsByKeywordAndTags(keyword, allTags, pageable);
        }

        return postRepository.findPostsByKeyword(keyword, pageable);
    }

    public Page<Post> getPosts(String keyword, String sortBy, String sortDir, int pageNo, int pageSize, List<String> author, List<Integer> tagIds) {
        if(keyword != null) {
           return searchPostsByKeyword(keyword, sortBy,
                    sortDir, pageNo, pageSize, author, tagIds);
        } else {
            return getAllPosts(sortBy, sortDir, pageNo, pageSize, author, tagIds);
        }
    }

    public List<String> getAllAuthors() {
        return postRepository.findAllAuthors();
    }

    public boolean checkPermission(int postId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || authentication.getPrincipal().equals("anonymousUser")) {
            return false;
        }

        String email = authentication.getName();
        User currentUser = userRepository.findByEmail(email);

        if (currentUser == null) {
            return false;
        }

        Post currentPost = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id : " + postId));

        String postAuthor = currentPost.getAuthor();

        return postAuthor.equalsIgnoreCase(currentUser.getUserName()) ||
                authentication.getAuthorities().stream()
                        .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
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
