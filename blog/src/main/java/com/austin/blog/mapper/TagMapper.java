package com.austin.blog.mapper;


import java.util.Set;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import com.austin.blog.domain.PostStatus;
import com.austin.blog.domain.dto.TagResponse;
import com.austin.blog.domain.entity.Post;
import com.austin.blog.domain.entity.Tag;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TagMapper {

    @Named("toTagResponse")
    @Mapping(target = "postCount", source = "posts", qualifiedByName = "calculatePostCount")
    TagResponse toTagResponse(Tag tag);

    @Named("calculatePostCount")
    default Integer calculatePostCount(Set<Post> posts) {
        if(posts == null){
            return 0;
        }
        return (int) posts.stream().filter(post -> PostStatus.Published.equals(post.getStatus())).count();
    }
}
