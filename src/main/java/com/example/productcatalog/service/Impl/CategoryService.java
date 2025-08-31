package com.example.productcatalog.service.Impl;

import com.example.productcatalog.dao.CategoryRepository;
import com.example.productcatalog.dto.CategoryDTO;
import com.example.productcatalog.model.Category;
import com.example.productcatalog.service.ICategoryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CategoryService implements ICategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryDTO> getAllCategories() {
        List<Category> categories = categoryRepository.findAllByOrderByIdAsc();

        return categories
                .stream()
                .map(value -> new CategoryDTO(
                        value.getId(),
                        value.getName(),
                        value.getDescription(),
                        value.isUpdate()))
                .toList();
    }

    @Override
    public CategoryDTO getCategoryById(Long id) {
        Optional<Category> category = categoryRepository.findById(id);
        return category.map(value -> new CategoryDTO(
                value.getId(),
                value.getName(),
                value.getDescription(),
                value.isUpdate())).orElse(null);
    }

    @Transactional
    @Override
    public void createCategory(CategoryDTO categoryDTO) {
        categoryRepository.save(
                Category.builder()
                        .name(categoryDTO.getName())
                        .description(categoryDTO.getDescription())
                        .build());
    }

    @Transactional
    @Override
    public void updateCategory(CategoryDTO categoryDTO) {
        categoryRepository.save(
                new Category(
                        categoryDTO.getId(),
                        categoryDTO.getName(),
                        categoryDTO.getDescription(),
                        categoryDTO.isUpdate()));
    }

    @Transactional
    @Override
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}