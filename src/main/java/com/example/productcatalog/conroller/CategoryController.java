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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@CrossOrigin(origins = "*", allowedHeaders = "*")
@AllArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    private final ProductService productService;

    @PostMapping("/update-category")
    public String updateCategory(Model model, @Valid @ModelAttribute("categoryUpdateDTO") CategoryDTO categoryUpdateDTO,
                                 BindingResult result) {
        if (result.hasErrors()) {
            model.addAttribute("products", productService.getAllProducts());
            model.addAttribute("categories", categoryService.getAllCategories());
            model.addAttribute("categoryDTO", new CategoryDTO());
            model.addAttribute("productDTO", new ProductDTO());

            return "home";
        }

        CategoryDTO categoryDTO = categoryService.getCategoryById(categoryUpdateDTO.getId());

        categoryService.updateCategory(new CategoryDTO(
                categoryDTO.getId(),
                categoryUpdateDTO.getName(),
                categoryUpdateDTO.getDescription(),
                false));

        return "redirect:/";
    }

    @GetMapping("/is-update-category")
    public String isUpdateCategory(@RequestParam("id") Long id, RedirectAttributes redirectAttributes) {
        CategoryDTO categoryDTO = categoryService.getCategoryById(id);

        categoryDTO.setUpdate(true);
        categoryService.updateCategory(categoryDTO);

        CategoryDTO categoryUpdateDTO = new CategoryDTO(categoryDTO.getId(),
                categoryDTO.getName(), categoryDTO.getDescription(), false);

        redirectAttributes.addFlashAttribute("categoryUpdateDTO", categoryUpdateDTO);

        return "redirect:/";
    }

    @GetMapping("/cancel-update-category")
    public String cancelUpdateCategory(@RequestParam("id") Long id) {
        CategoryDTO categoryDTO = categoryService.getCategoryById(id);
        categoryDTO.setUpdate(false);
        categoryService.updateCategory(categoryDTO);

        return "redirect:/";
    }

    @GetMapping("/delete-category")
    public String deleteCategory(@RequestParam("id") Long id) {
        categoryService.deleteCategory(id);

        return "redirect:/";
    }

    @PostMapping("/add-category")
    public String addCategory(Model model, @Valid @ModelAttribute("categoryDTO") CategoryDTO categoryDTO,
                              BindingResult result) {
        if (result.hasErrors()) {
            model.addAttribute("products", productService.getAllProducts());
            model.addAttribute("categories", categoryService.getAllCategories());
            model.addAttribute("productDTO", new ProductDTO());
            model.addAttribute("categoryUpdateDTO", new CategoryDTO());

            return "home";
        }

        categoryService.createCategory(categoryDTO);

        return "redirect:/";
    }
}