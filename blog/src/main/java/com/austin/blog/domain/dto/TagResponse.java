package com.austin.blog.domain.dto;
import java.util.UUID;

import lombok.*;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TagResponse {
    private UUID id;
    private String name;
    private Integer postCount;

}
