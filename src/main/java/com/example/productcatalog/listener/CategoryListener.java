package com.example.productcatalog.listener;

import com.example.productcatalog.model.Category;
import jakarta.persistence.PreRemove;
import org.springframework.stereotype.Component;

@Component
public class CategoryListener {
    @PreRemove
    public void onPreRemove(Category category) {
        category.getProducts().forEach(product -> {
            product.setCategory(null);
            if (product.isActive()) {
                product.setActive(false);
            }
        });
    }
}