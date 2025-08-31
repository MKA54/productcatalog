package com.example.productcatalog.service;

import com.example.productcatalog.dto.ProductDTO;

import java.util.List;

public interface IProductService {
    public List<ProductDTO> getAllProducts();

    public ProductDTO getProductById(Long id);

    public void createProduct(ProductDTO productDTO);

    public void updateProduct(ProductDTO productDTO);

    public void deleteProduct(Long id);

    public List<ProductDTO> getAllByCategory(Long id);

    public List<ProductDTO> getAllByName(String name);

    public List<ProductDTO> getAllByPrice(Double startPrice, Double endPrice);
}