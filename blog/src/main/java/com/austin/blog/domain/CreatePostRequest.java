package com.austin.blog.domain;
import lombok.*;
import java.util.UUID;
import java.util.Set;
import java.util.HashSet;
import lombok.Builder;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreatePostRequest {
    private String title;
    private String content;
    private UUID categoryId;
    @Builder.Default
    private Set<UUID> tagIds = new HashSet<>();
    private PostStatus status;

}
