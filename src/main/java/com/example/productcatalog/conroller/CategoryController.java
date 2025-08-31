package com.example.productcatalog.conroller;

import com.example.productcatalog.conroller.validated.Create;
import com.example.productcatalog.dto.CategoryDTO;
import com.example.productcatalog.dto.ProductDTO;
import com.example.productcatalog.service.Impl.CategoryService;
import com.example.productcatalog.service.Impl.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@CrossOrigin(origins = "*", allowedHeaders = "*")
@AllArgsConstructor
@Tag(name = "Категории", description = "Функционал: добавить, " +
        "обновить, удалить и изменить состояние категории")
public class CategoryController {
    private final CategoryService categoryService;
    private final ProductService productService;

    @Operation(summary = "Обновить")
    @PostMapping("/update-category")
    public String updateCategory(@RequestParam("id") @NotNull Long id,
                                 @RequestParam("name") @NotNull @NotBlank String name,
                                 @RequestParam("description") String description) {
        if (categoryService.getCategoryById(id) == null) {
            return "redirect:/";
        }

        System.out.println("Параметры  " + id + " " + name + " " + description);
        System.out.println(categoryService.getCategoryById(id));

        categoryService.updateCategory(CategoryDTO.builder().
                id(id).
                name(name).
                description(description).
                isUpdate(false).
                build());

        System.out.println(categoryService.getCategoryById(id));

        return "redirect:/";
    }

    @Operation(summary = "Перевести в состояние обновления")
    @GetMapping("/is-update-category")
    public String isUpdateCategory(@RequestParam("id") @NotNull Long id,
                                   RedirectAttributes redirectAttributes) {
        CategoryDTO categoryDTO = categoryService.getCategoryById(id);

        if (categoryDTO == null) {
            return "redirect:/";
        }

        categoryDTO.setUpdate(true);
        categoryService.updateCategory(categoryDTO);

        CategoryDTO categoryUpdateDTO = CategoryDTO.builder()
                .id(categoryDTO.getId())
                .name(categoryDTO.getName())
                .description(categoryDTO.getDescription())
                .isUpdate(categoryDTO.isUpdate())
                .build();

        redirectAttributes.addFlashAttribute("categoryUpdateDTO", categoryUpdateDTO);

        return "redirect:/";
    }

    @Operation(summary = "Отмена обновления")
    @GetMapping("/cancel-update-category")
    public String cancelUpdateCategory(@RequestParam("id") @NotNull Long id) {
        CategoryDTO categoryDTO = categoryService.getCategoryById(id);

        if (categoryDTO == null) {
            return "redirect:/";
        }

        categoryDTO.setUpdate(false);
        categoryService.updateCategory(categoryDTO);

        return "redirect:/";
    }

    @Operation(summary = "Удалить")
    @GetMapping("/delete-category")
    public String deleteCategory(@RequestParam("id") @NotNull Long id) {
        categoryService.deleteCategory(id);
        return "redirect:/";
    }

    @Operation(summary = "Добавить")
    @PostMapping("/add-category")
    public String addCategory(Model model, @Validated(Create.class) @ModelAttribute("categoryDTO") CategoryDTO categoryDTO,
                              BindingResult result) {
        if (result.hasErrors()) {
            model.addAttribute("products", productService.getAllProducts());
            model.addAttribute("categories", categoryService.getAllCategories());
            model.addAttribute("categoryUpdateDTO", new CategoryDTO());
            model.addAttribute("productDTO", new ProductDTO());
            model.addAttribute("productUpdateDTO", new ProductDTO());

            return "home";
        }

        categoryService.createCategory(categoryDTO);

        return "redirect:/";
    }
}