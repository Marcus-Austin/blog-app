package com.austin.blog.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.austin.blog.domain.dto.CreateTagsRequest;
import com.austin.blog.domain.dto.TagResponse;
import com.austin.blog.domain.entity.Tag;
import com.austin.blog.mapper.TagMapper;
import com.austin.blog.service.TagService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;
    private final TagMapper tagMapper;

    @GetMapping
    public ResponseEntity<List<TagResponse>>getAllTags() {
        List<Tag> tags = tagService.getTags();
        List<TagResponse> tagResponse = tags.stream()
                .map(tagMapper::toTagResponse)
                .toList();
                return ResponseEntity.ok(tagResponse);
        
    }

    @PostMapping
    public ResponseEntity<List<TagResponse>> createTags(@RequestBody CreateTagsRequest createTagsRequest){
        List<Tag> savedTags = tagService.createTags(createTagsRequest.getNames());
        List<TagResponse> createdtagResponses = savedTags.stream().map(tagMapper::toTagResponse).toList();
        return new ResponseEntity<>(createdtagResponses, HttpStatus.CREATED);
    }
    

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable UUID id){
        tagService.deleteTagById(id);
        return ResponseEntity.noContent().build();
    }
}
