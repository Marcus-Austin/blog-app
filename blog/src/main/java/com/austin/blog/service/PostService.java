package com.austin.blog.service;

import java.util.List;
import java.util.UUID;

import com.austin.blog.domain.CreatePostRequest;
import com.austin.blog.domain.UpdatePostRequest;
import com.austin.blog.domain.entity.Post;
import com.austin.blog.domain.entity.User;

public interface PostService {
    Post getPost(UUID id);
    List<Post> getAllPosts(UUID categoryId,UUID tagId);
    List<Post> getDraftPosts(User user);
    Post createPost(User user,CreatePostRequest createPostRequest);
    Post updatePost(UUID id, UpdatePostRequest updatePostRequest);
    void deletePost(UUID id);
}
