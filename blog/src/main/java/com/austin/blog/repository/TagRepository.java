package com.austin.blog.repository;
import java.util.List;
import java.util.UUID;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.austin.blog.domain.entity.Tag;
public interface TagRepository extends JpaRepository<Tag,UUID>{

    @Query("SELECT t FROM Tag t LEFT JOIN FETCH t.posts")
    List<Tag> findAllWithPostCount();
    List<Tag> findByNameIn(Set<String> names);
}
