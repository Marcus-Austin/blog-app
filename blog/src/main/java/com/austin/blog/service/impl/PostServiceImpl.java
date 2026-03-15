package com.austin.blog.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.austin.blog.domain.CreatePostRequest;
import com.austin.blog.domain.PostStatus;
import com.austin.blog.domain.UpdatePostRequest;
import com.austin.blog.domain.entity.Category;
import com.austin.blog.domain.entity.Post;
import com.austin.blog.domain.entity.Tag;
import com.austin.blog.domain.entity.User;
import com.austin.blog.repository.PostRepository;
import com.austin.blog.service.CategoryService;
import com.austin.blog.service.PostService;
import com.austin.blog.service.TagService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final CategoryService categoryService;
    private final TagService tagService;
    private static final int WORDS_PER_MINUTE = 200;

    @Override
    @Transactional(readOnly = true)
    public List<Post> getAllPosts(UUID categoryId, UUID tagId) {
        if(categoryId != null && tagId != null){
            Category category = categoryService.getCategoryById(categoryId);
            Tag tag = tagService.getTagById(tagId);
            return postRepository.findAllByStatusAndCategoryAndTagsContaining(
            PostStatus.Published,
            category,
            tag    
            );
        }
        if(categoryId != null){
            Category category = categoryService.getCategoryById(categoryId);
            return postRepository.findAllByStatusAndCategory(
                PostStatus.Published,
                category
            );
        }
        if(tagId != null){
            Tag tag = tagService.getTagById(tagId);
            return postRepository.findAllByStatusAndTagsContaining(
                PostStatus.Published,
                tag
            );
        }
        return postRepository.findAllByStatus(PostStatus.Published);
    }

    @Override
    public List<Post> getDraftPosts(User user) {
        return postRepository.findAllByAuthorAndStatus(user, PostStatus.Draft);
    }

    @Override
    @Transactional
    public Post createPost(User user, CreatePostRequest createPostRequest) {
       Post newPost = new Post();
         newPost.setTitle(createPostRequest.getTitle());
         newPost.setContent(createPostRequest.getContent());
         newPost.setAuthor(user);
         newPost.setStatus(createPostRequest.getStatus());
         newPost.setReadingTime(calculateReadingTime(createPostRequest.getContent()));

         Category category = categoryService.getCategoryById(createPostRequest.getCategoryId());
         newPost.setCategory(category);
         Set<UUID> tagIds = createPostRequest.getTagIds();
         List<Tag> tags = tagService.getTagsByIds(tagIds);
         newPost.setTags(new HashSet<>(tags));
         
         return postRepository.save(newPost);
    }

    private Integer calculateReadingTime(String content){
        if(content == null || content.isEmpty()){
            return 0;
        }
        int wordCount = content.trim().split("\\s+").length;
        return (int) Math.ceil((double) wordCount / WORDS_PER_MINUTE);
    }

    @Override
    @Transactional
    public Post updatePost(UUID id, UpdatePostRequest updatePostRequest) {
      Post existingPost = postRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("post does not exist with id" + id));
      existingPost.setTitle(updatePostRequest.getTitle());
      String postContent = updatePostRequest.getContent();
      existingPost.setContent(postContent);
      existingPost.setStatus(updatePostRequest.getStatus());
      existingPost.setReadingTime(calculateReadingTime(postContent));

      UUID updatePostRequestCategoryId = updatePostRequest.getCategoryId();
        if(!existingPost.getCategory().getId().equals(updatePostRequestCategoryId)) {
            Category newCategory = categoryService.getCategoryById(updatePostRequestCategoryId);
            existingPost.setCategory(newCategory);
        }

        Set<UUID> existingTagIds = existingPost.getTags().stream().map(Tag::getId).collect(Collectors.toSet());
        Set<UUID> updatePostRequestTagIds = updatePostRequest.getTagIds();
        if(!existingTagIds.equals(updatePostRequestTagIds)) {
            List<Tag> newTags = tagService.getTagsByIds(updatePostRequestTagIds);
            existingPost.setTags(new HashSet<>(newTags));
        }

        return postRepository.save(existingPost);
    }

    @Override
    public Post getPost(UUID id) {
         return postRepository
         .findById(id).orElseThrow(()-> new EntityNotFoundException("post does not exist with id" + id));
    }

    @Override
    public void deletePost(UUID id) {
      Post post = getPost(id);
      postRepository.delete(post);
        
    }

    

    

    
}
