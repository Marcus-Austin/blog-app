package com.austin.blog.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import com.austin.blog.domain.PostStatus;
import com.austin.blog.domain.dto.CategoryDto;
import com.austin.blog.domain.dto.CreateCategoryRequest;
import com.austin.blog.domain.entity.Category;
import com.austin.blog.domain.entity.Post;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    @Mapping(target = "postCount", source = "posts", qualifiedByName = "calculetePostCounts")
    CategoryDto toDto(Category category);

    Category toEntity(CreateCategoryRequest request);

    @Named("calculetePostCounts")
    default Long calculetePostCounts(List<Post> posts){
        if(null == posts){
            return 0L;
        }
        return posts.stream().filter(post -> PostStatus.Published.equals(post.getStatus()))
        .count();
    }
}
