package com.austin.blog.service.impl;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.austin.blog.domain.entity.Tag;
import com.austin.blog.service.TagService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import com.austin.blog.repository.TagRepository;
import lombok.*;
@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService{

    private final TagRepository tagRepository;

    

    @Override
    public List<Tag> getTags() {
       
        return tagRepository.findAllWithPostCount();
    }

    @Transactional
    @Override
    public List<Tag> createTags(Set<String> tagNames) {
        List<Tag> existingTags = tagRepository.findByNameIn(tagNames);
        
        Set<String> existingTagNames = existingTags.stream()
                .map(Tag::getName)
                .collect(Collectors.toSet());

        List<Tag> newTags = tagNames.stream()
                .filter(name -> !existingTagNames.contains(name))
                .map(name -> Tag.builder()
                        .name(name)
                        .posts(new HashSet<>())
                        .build())
                .toList();

                List<Tag> savedTags = new ArrayList<>();
                if(!newTags.isEmpty()){
                    savedTags = tagRepository.saveAll(newTags);
                }
                savedTags.addAll(existingTags);
                return savedTags;
    }

        @Transactional
        @Override
            public void deleteTagById(UUID id) {
              tagRepository.findById(id).ifPresent(tag -> {
                if(!tag.getPosts().isEmpty()){
                    throw new IllegalStateException("Cannot delete tag that is associated with posts");
                }
                tagRepository.deleteById(id);
              });
                
            }

        @Override
        public Tag getTagById(UUID id) {
            return tagRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Tag not found with id: " + id));
        }

        @Override
        public List<Tag> getTagsByIds(Set<UUID> ids) {
            List <Tag> foundTags = tagRepository.findAllById(ids);
            if(foundTags.size() != ids.size()){
                throw new EntityNotFoundException("Not all Specified tags ids exist");
            }
            return foundTags;
        }
    
        

            
}
