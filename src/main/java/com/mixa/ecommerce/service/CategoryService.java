package com.mixa.ecommerce.service;

import com.mixa.ecommerce.model.Category;
import com.mixa.ecommerce.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories() { return categoryRepository.findAll(); }
    public Category getCategoryById(Long id) { return categoryRepository.findById(id).orElse(null); }
    public Category addCategory(Category category) { return categoryRepository.save(category); }
    public Category updateCategory(Long id, Category category) {
        Category existing = categoryRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setCategoryName(category.getCategoryName());
            existing.setCategoryDescription(category.getCategoryDescription());
            return categoryRepository.save(existing);
        }
        return null;
    }
    public void deleteCategory(Long id) { categoryRepository.deleteById(id); }
}