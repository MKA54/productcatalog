package com.example.productcatalog.dao;

import com.example.productcatalog.model.Category;
import com.example.productcatalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findAllByOrderByIdAsc();
    List<Product> getAllByCategory(Category category);

    List<Product> getAllByCategory_Id(Long categoryId);

    List<Product> getAllByName(String name);

    List<Product> getAllByPriceBetween(double priceAfter, double priceBefore);
}