package com.austin.blog.controllers;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.austin.blog.domain.dto.CategoryDto;
import com.austin.blog.domain.dto.CreateCategoryRequest;
import com.austin.blog.domain.entity.Category;
import com.austin.blog.mapper.CategoryMapper;
import com.austin.blog.service.CategoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping
    public ResponseEntity<List<CategoryDto>> listCategory(){
    List<CategoryDto> categories = categoryService.listCategories()
    .stream().map(categoryMapper::toDto).toList();
    return ResponseEntity.ok(categories);
    }

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(@RequestBody 
    @Valid CreateCategoryRequest request){
     Category categoryToCreate = categoryMapper.toEntity(request);
     Category createdCategory = categoryService.createCategory(categoryToCreate);
     return new ResponseEntity<>(
     categoryMapper.toDto(createdCategory),
     HttpStatus.CREATED
     );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable UUID id){
        categoryService.deleteCategory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
