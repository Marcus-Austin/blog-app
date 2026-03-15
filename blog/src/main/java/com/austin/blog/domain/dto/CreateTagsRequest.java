package com.austin.blog.domain.dto;
import java.util.Set;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateTagsRequest {

    @NotEmpty(message = "At last one tag must be named")
    @Size(max = 10, message = "A maximum of {max} tags must be created")
    private Set<
    @Size(min = 2, max = 30, message = "Tag names must be between {min} and {max} characters long")
    @Pattern(regexp = "^[\\w\\s-]+$", message = "Tag names can only contain letters, numbers, spaces, underscores, and hyphens") 
    String> names;
}
