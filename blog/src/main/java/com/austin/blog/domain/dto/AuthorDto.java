package com.austin.blog.domain.dto;
import lombok.*;
import java.util.*;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthorDto {
    private UUID id;
    private String name;

}
