package com.austin.blog.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.austin.blog.domain.CreatePostRequest;
import com.austin.blog.domain.UpdatePostRequest;
import com.austin.blog.domain.dto.CreatePostRequestDto;
import com.austin.blog.domain.dto.PostDto;
import com.austin.blog.domain.dto.UpdatePostRequestDto;
import com.austin.blog.domain.entity.Post;



@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PostMapper {

    @Mapping(target = "author", source = "author")
    @Mapping(target = "categorys", source = "category")
    @Mapping(target = "tags", source = "tags")
    PostDto toDto(Post post);

    CreatePostRequest toCreatePostRequest(CreatePostRequestDto dto);

    UpdatePostRequest toUpdatePostRequest(UpdatePostRequestDto updatePostRequestDto);
}
