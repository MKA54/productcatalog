package com.example.productcatalog.service;

import com.example.productcatalog.dto.CategoryDTO;

import java.util.List;

public interface ICategoryService {
    public List<CategoryDTO> getAllCategories();
    public CategoryDTO getCategoryById(Long id);
    public void createCategory(CategoryDTO categoryDTO);
    public void updateCategory(CategoryDTO categoryDTO);
    public void deleteCategory(Long id);
}