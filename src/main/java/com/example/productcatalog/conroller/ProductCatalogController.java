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

import java.util.ArrayList;
import java.util.List;

@Controller
@AllArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProductCatalogController {
    private final CategoryService categoryService;
    private final ProductService productService;

    @GetMapping("/")
    public String getProductCatalog(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("categoryDTO", new CategoryDTO());
        model.addAttribute("productDTO", new ProductDTO());

        List<CategoryDTO> categories = categoryService.getAllCategories();
        model.addAttribute("categories", categories);

        List<CategoryDTO> categoriesSelectProduct = new ArrayList<>(categories);
        if (!categories.isEmpty()) {
            categoriesSelectProduct.add(CategoryDTO.builder().id(null).name("Убрать категорию").build());
        }

        model.addAttribute("categoriesSelectProduct", categoriesSelectProduct);

        if (model.getAttribute("categoryUpdateDTO") == null) {
            model.addAttribute("categoryUpdateDTO", new CategoryDTO());
        }

        if (model.getAttribute("productUpdateDTO") == null) {
            model.addAttribute("productUpdateDTO", new ProductDTO());
        }

        return "home";
    }
}