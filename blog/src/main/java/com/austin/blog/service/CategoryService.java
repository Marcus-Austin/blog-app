package com.austin.blog.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.austin.blog.domain.entity.Category;

@Service
public interface CategoryService {
    List<Category> listCategories();
    Category createCategory(Category category);
    void deleteCategory(UUID id);
    Category getCategoryById(UUID id);

}
