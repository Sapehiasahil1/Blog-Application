package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Tag;
import com.example.BlogApplicationProject.exception.custom.ResourceNotFoundException;
import com.example.BlogApplicationProject.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;

    @Autowired
    public TagServiceImpl(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public Tag addTag(Tag tag) {
        Date today = new Date();

        tag.setCreatedAt(today);
        tag.setUpdatedAt(today);

        return tagRepository.save(tag);
    }

    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }

    public Tag getTagById(int tagId) {
        return tagRepository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Tag not found with id " + tagId));
    }
}
