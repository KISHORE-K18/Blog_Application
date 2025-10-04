package com.project.Blog.Service.impl;

import com.project.Blog.Models.Tag;
import com.project.Blog.Repository.TagRepository;
import com.project.Blog.Service.TagService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class tagServiceImpl implements TagService {

    @Autowired
    private TagRepository tagRepository;

    @Override
    public List<Tag> getTags() {
        return tagRepository.findAllWithPostCount();
    }

    @Override
    public List<Tag> createTags(Set<String> tagnames) {
        List<Tag> existingTags=tagRepository.findByNameIn(tagnames);

        Set<String> existingTagNames=existingTags.stream()
                .map(Tag::getName)
                .collect(Collectors.toSet());

        List<Tag> newTags=tagnames.stream()
                .filter(name->!existingTagNames.contains(name))
                .map(name->Tag.builder()
                        .name(name)
                        .posts(new HashSet<>())
                        .build())
                        .toList();

        List<Tag> savedTags=new ArrayList<>();
        if(!newTags.isEmpty()){
            savedTags=tagRepository.saveAll(newTags);
        }

        savedTags.addAll(existingTags);

        return savedTags;
    }

    @Override
    public void deleteTags(UUID id) {
        tagRepository.findById(id).ifPresent(tag->{
            if(!tag.getPosts().isEmpty()){
                throw new IllegalStateException("cannot delete tag with posts");
            }
            tagRepository.deleteById(id);
        });
    }

    @Override
    public Tag getTagById(UUID id) {
        return tagRepository.findById(id)
                .orElseThrow(()->new EntityNotFoundException("cannot find tag with id"));
    }

    @Override
    public List<Tag> getTagByIds(Set<UUID> ids) {
        List<Tag> foundTags =tagRepository.findAllById(ids);

        if(foundTags.size()!=ids.size()){
            throw new EntityNotFoundException("not all specified tag ids exist");

        }
        return foundTags;
    }
}
