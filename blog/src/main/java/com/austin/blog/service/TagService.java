package com.austin.blog.service;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import com.austin.blog.domain.entity.Tag;
public interface TagService {

    List<Tag>getTags();
    List<Tag> createTags(Set<String> tagNames);
    void deleteTagById(UUID id);
    Tag getTagById(UUID id);
    List<Tag> getTagsByIds(Set<UUID> ids);
}
