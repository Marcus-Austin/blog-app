package com.austin.blog.controllers;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.austin.blog.domain.CreatePostRequest;
import com.austin.blog.domain.UpdatePostRequest;
import com.austin.blog.domain.dto.CreatePostRequestDto;
import com.austin.blog.domain.dto.PostDto;
import com.austin.blog.domain.dto.UpdatePostRequestDto;
import com.austin.blog.domain.entity.Post;
import com.austin.blog.domain.entity.User;
import com.austin.blog.mapper.PostMapper;
import com.austin.blog.service.PostService;
import com.austin.blog.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping(path = "/api/v1/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final PostMapper postMapper;
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPosts(
        @RequestParam(required = false) UUID categoryId,
        @RequestParam(required = false) UUID TagId){
         List<Post> posts = postService.getAllPosts(categoryId,TagId);
         List<PostDto> postDto = posts.stream().map(postMapper::toDto).toList();
            return ResponseEntity.ok(postDto);
        }

    
     @GetMapping("/drafts")
     public ResponseEntity<List<PostDto>> getDrafts(@RequestAttribute UUID userId){
      User loggedInUser = userService.getUserById(userId);
      List<Post> draftPosts = postService.getDraftPosts(loggedInUser);
      List<PostDto> postDtos = draftPosts.stream().map(postMapper::toDto).toList();
      return ResponseEntity.ok(postDtos);
     }

     @PostMapping
     public ResponseEntity<PostDto> createPost(
     @Valid @RequestBody CreatePostRequestDto createPostsRequestDto,
      @RequestAttribute UUID userId  
     ){
        User loggedInUser = userService.getUserById(userId);
        CreatePostRequest createPostRequest = postMapper.toCreatePostRequest(createPostsRequestDto);
        Post createdPost = postService.createPost(loggedInUser, createPostRequest);
        PostDto createPostDto = postMapper.toDto(createdPost);
        return new ResponseEntity<>(createPostDto, HttpStatus.CREATED);
     }

     @PutMapping(path = "/{id}")
     public ResponseEntity<PostDto> updatePost(@PathVariable UUID id,
      @Valid @RequestBody UpdatePostRequestDto updatePostRequestDto
     ){
      UpdatePostRequest updatePostRequest = postMapper.toUpdatePostRequest(updatePostRequestDto);
      Post updatePost = postService.updatePost(id, updatePostRequest);
      PostDto updatePostDto = postMapper.toDto(updatePost);
      return ResponseEntity.ok(updatePostDto);
     }

     @GetMapping("/{id}")
     public ResponseEntity<PostDto> getPost(@PathVariable UUID id){
      Post post = postService.getPost(id);
      PostDto postDto = postMapper.toDto(post);
      return ResponseEntity.ok(postDto);
     }

     @DeleteMapping("/{id}")
     public ResponseEntity<Void> deletePost(@PathVariable UUID id){
      postService.deletePost(id);
      return ResponseEntity.noContent().build();
     }

}
