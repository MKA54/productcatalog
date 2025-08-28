package com.example.productcatalog.service.Impl;

import com.example.productcatalog.dao.ProductRepository;
import com.example.productcatalog.dto.CategoryDTO;
import com.example.productcatalog.dto.ProductDTO;
import com.example.productcatalog.model.Category;
import com.example.productcatalog.model.Product;
import com.example.productcatalog.service.IProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService implements IProductService {
    private final ProductRepository productRepository;

    @Override
    public List<ProductDTO> getAllProducts() {
        List<Product> categories = productRepository.findAll();

        return categories
                .stream()
                .map(value -> new ProductDTO(
                        value.getId(),
                        value.getName(),
                        value.getDescription(),
                        value.getPrice(),
                        value.getImagePath(),
                        value.getDateAddToCatalog(),
                        value.isActive(),
                        new CategoryDTO(
                                value.getCategory().getId(),
                                value.getCategory().getName(),
                                value.getCategory().getDescription(),
                                value.getCategory().isUpdate()
                        )))
                .toList();
    }

    @Override
    public ProductDTO getProductById(Long id) {
        return null;
    }

    @Transactional
    @Override
    public void createProduct(ProductDTO productDTO) {
        productRepository.save(Product.builder()
                .name(productDTO.getName())
                .description(productDTO.getDescription())
                .price(productDTO.getPrice())
                .imagePath(productDTO.getImagePath())
                .category(new Category(productDTO.getCategoryDTO().getId(),
                        productDTO.getCategoryDTO().getName(),
                        productDTO.getCategoryDTO().getDescription(),
                        productDTO.getCategoryDTO().isUpdate()))
                .build());
    }

    @Override
    public void updateProduct(ProductDTO productDTO) {

    }

    @Override
    public void deleteProduct(Long id) {

    }
}