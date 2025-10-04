package com.project.Blog.Controller;

import com.project.Blog.Dto.CreateTagRequest;
import com.project.Blog.Dto.TagResponse;
import com.project.Blog.Mapper.TagMapper;
import com.project.Blog.Models.Tag;
import com.project.Blog.Service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
public class TagController {
    private final TagService tagService;
    private final TagMapper tagMapper;
    @GetMapping
    public ResponseEntity<List<TagResponse>> getTags() {

        List<Tag> tags = tagService.getTags();
        List<TagResponse> tagResponses = tags.stream()
                .map(tagMapper::toTagResponse).toList();
        return ResponseEntity.ok(tagResponses);


    }
    @PostMapping
    public ResponseEntity<List<TagResponse>> addTag(@RequestBody CreateTagRequest createTagRequest) {
        List<Tag> savesTags=tagService.createTags(createTagRequest.getNames());

        List<TagResponse> createdTagResponses=savesTags.stream()
                .map(tagMapper::toTagResponse).toList();

        return new ResponseEntity<>(createdTagResponses, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable UUID id) {
            tagService.deleteTags(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
