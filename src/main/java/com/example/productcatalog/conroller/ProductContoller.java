package com.example.productcatalog.conroller;

import com.example.productcatalog.dto.CategoryDTO;
import com.example.productcatalog.dto.ProductDTO;
import com.example.productcatalog.service.Impl.CategoryService;
import com.example.productcatalog.service.Impl.ProductService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
@AllArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProductContoller {
    private final CategoryService categoryService;
    private final ProductService productService;
    private final Path staticPath = Paths.get("src/main/resources/static/images");

    @PostMapping("/add-product")
    public String addProduct(
            Model model,
            @RequestParam("category_select") CategoryDTO categoryDTO,
            @RequestParam("file") MultipartFile file,
            @Valid @ModelAttribute("productDTO") ProductDTO productDTO, BindingResult result) throws IOException {
        if (result.hasErrors()) {
            model.addAttribute("products", productService.getAllProducts());
            model.addAttribute("categories", categoryService.getAllCategories());
            model.addAttribute("categoryDTO", new CategoryDTO());
            model.addAttribute("categoryUpdateDTO", new CategoryDTO());

            return "home";
        }

        if (!file.isEmpty()) {
            String imageName = file.getOriginalFilename();
            assert imageName != null;
            Path targetFilePath = staticPath.resolve(imageName);
            file.transferTo(new File(targetFilePath.toUri()));

            productDTO.setImagePath("images/" + imageName);
        }

        return "redirect:/";
    }
}
