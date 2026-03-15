package com.austin.blog.domain.dto;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

import com.austin.blog.domain.PostStatus;

import lombok.*;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PostDto {
    private UUID id;
    private String title;
    private String content;
    private AuthorDto author;
    private CategoryDto categorys;
    private Set<TagResponse> tags;
    private Integer readingTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private PostStatus status;

}
