package com.austin.blog.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.austin.blog.domain.entity.Category;
import com.austin.blog.repository.CategoryRepository;
import com.austin.blog.service.CategoryService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> listCategories() {
        return categoryRepository.findAllWithPostCount();
    }

    @Override
    @Transactional
    public Category createCategory(Category category) {
        String categoryName = category.getName();
        if(categoryRepository.existsByNameIgnoreCase(categoryName)){
            throw new IllegalArgumentException("Category with name '%s' already exists".formatted(categoryName));
        }
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(UUID id) {
       Optional <Category> category = categoryRepository.findById(id);
       if(category.isPresent()){
        if(!category.get().getPosts().isEmpty()){
            throw new IllegalStateException("Cannot delete category with associated posts");
        }
        categoryRepository.deleteById(id);
       }
    }

    @Override
    public Category getCategoryById(UUID id) {
        return categoryRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Category with id '%s' not found".formatted(id)));
    }

}
