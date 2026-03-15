package com.austin.blog.repository;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.austin.blog.domain.PostStatus;
import com.austin.blog.domain.entity.Category;
import com.austin.blog.domain.entity.Post;
import com.austin.blog.domain.entity.Tag;
import com.austin.blog.domain.entity.User;
public interface PostRepository extends JpaRepository<Post,UUID>{
List<Post> findAllByStatusAndCategoryAndTagsContaining(PostStatus status, Category category, Tag tag);
List<Post> findAllByStatusAndCategory(PostStatus status, Category category);
List<Post> findAllByStatusAndTagsContaining(PostStatus status, Tag tag);
List<Post> findAllByStatus(PostStatus status);
List<Post> findAllByAuthorAndStatus(User author, PostStatus status);
}
