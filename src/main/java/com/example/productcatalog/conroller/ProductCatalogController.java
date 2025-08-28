package com.example.productcatalog.conroller;

import com.example.productcatalog.dto.CategoryDTO;
import com.example.productcatalog.dto.ProductDTO;
import com.example.productcatalog.service.Impl.CategoryService;
import com.example.productcatalog.service.Impl.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@AllArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProductCatalogController {
    private final CategoryService categoryService;
    private final ProductService productService;

    @GetMapping("/")
    public String getProductCatalog(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("categoryDTO", new CategoryDTO());
        model.addAttribute("productDTO", new ProductDTO());

        if (model.getAttribute("categoryUpdateDTO") == null) {
            model.addAttribute("categoryUpdateDTO", new CategoryDTO());
        }

        return "home";
    }
}