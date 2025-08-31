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
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductService implements IProductService {
    private final ProductRepository productRepository;

    @Override
    public List<ProductDTO> getAllProducts() {
        List<Product> products = productRepository.findAllByOrderByIdAsc();
        return products
                .stream()
                .map(this::getProductDTO)
                .toList();
    }

    @Override
    public List<ProductDTO> getAllByCategory(Long id) {
        List<Product> products = productRepository.getAllByCategory_Id(id);
        return products
                .stream()
                .map(this::getProductDTO)
                .toList();
    }

    @Override
    public List<ProductDTO> getAllByName(String name) {
        List<Product> products = productRepository.getAllByName(name);
        return products
                .stream()
                .map(this::getProductDTO)
                .toList();
    }

    @Override
    public List<ProductDTO> getAllByPrice(Double startPrice, Double endPrice) {
        List<Product> products = productRepository.getAllByPriceBetween(startPrice, endPrice);
        return products
                .stream()
                .map(this::getProductDTO)
                .toList();
    }

    @Override
    public ProductDTO getProductById(Long id) {
        Optional<Product> product = productRepository.findById(id);
        return product.map(this::getProductDTO).orElse(null);
    }

    @Transactional
    @Override
    public void createProduct(ProductDTO productDTO) {
        productRepository.save(Product.builder()
                .name(productDTO.getName())
                .description(productDTO.getDescription())
                .price(productDTO.getPrice())
                .imagePath(productDTO.getImagePath())
                .category(new Category(productDTO.getCategory().getId()))
                .build());
    }

    @Transactional
    @Override
    public void updateProduct(ProductDTO productDTO) {
        Product product = Product.builder()
                .id(productDTO.getId())
                .name(productDTO.getName())
                .description(productDTO.getDescription())
                .price(productDTO.getPrice())
                .imagePath(productDTO.getImagePath())
                .isActive(productDTO.getIsActive())
                .isUpdate(productDTO.isUpdate())
                .category(productDTO.getCategory() != null ? Category.builder()
                        .id(productDTO.getCategory().getId())
                        .build() : null)
                .build();

        productRepository.save(product);
    }

    @Transactional
    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    private ProductDTO getProductDTO(Product value) {
        return ProductDTO.builder()
                .id(value.getId())
                .name(value.getName())
                .description(value.getDescription())
                .price(value.getPrice())
                .imagePath(value.getImagePath())
                .dateAddToCatalog(value.getDateAddToCatalog())
                .isActive(value.isActive())
                .isUpdate(value.isUpdate())
                .category(value.getCategory() != null ? CategoryDTO.builder()
                        .id(value.getCategory().getId())
                        .name(value.getCategory().getName())
                        .description(value.getCategory().getDescription())
                        .isUpdate(value.isUpdate())
                        .build() : null)
                .build();
    }
}