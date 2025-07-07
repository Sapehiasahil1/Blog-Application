package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Tag;

import java.util.List;

public interface TagService {
    Tag addTag(Tag tag);
    List<Tag> getAllTags();
    Tag getTagById(int tagId);
}
