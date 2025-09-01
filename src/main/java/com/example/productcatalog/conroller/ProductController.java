package com.example.productcatalog.conroller;

import com.example.productcatalog.conroller.validated.Create;
import com.example.productcatalog.conroller.validated.Update;
import com.example.productcatalog.dto.CategoryDTO;
import com.example.productcatalog.dto.ProductDTO;
import com.example.productcatalog.service.Impl.CategoryService;
import com.example.productcatalog.service.Impl.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
@AllArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
@Tag(name = "Продукты", description = "Функционал: добавить, " +
        "обновить, удалить и изменить состояние категории")
public class ProductController {
    private final CategoryService categoryService;
    private final ProductService productService;
    private final Path staticPath = Paths.get("src/main/resources/static/images");

    @PostMapping("/add-product")
    @Operation(summary = "Добавить")
    public String addProduct(
            Model model,
            @RequestParam("file") MultipartFile file,
            @Validated(Create.class) @ModelAttribute("productDTO") ProductDTO productDTO, BindingResult result)
            throws IOException {
        if (result.hasErrors()) {
            model.addAttribute("products", productService.getAllProducts());
            model.addAttribute("categories", categoryService.getAllCategories());
            model.addAttribute("categoryDTO", new CategoryDTO());
            model.addAttribute("categoryUpdateDTO", new CategoryDTO());
            model.addAttribute("productUpdateDTO", new ProductDTO());

            return "home";
        }

        if (!file.isEmpty()) {
            String imageName = file.getOriginalFilename();
            assert imageName != null;
            Path targetFilePath = staticPath.resolve(imageName);
            file.transferTo(new File(targetFilePath.toUri()));

            productDTO.setImagePath("/images/" + imageName);
        }

        productService.createProduct(productDTO);

        return "redirect:/";
    }

    @Operation(summary = "Обновить")
    @PostMapping("/update-product")
    @ResponseBody
    public ResponseEntity<String> updateProduct(@Validated(Create.class) ProductDTO productDTO) {
        if (productDTO == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Ошибка при обновлении продукта");
        }

        productService.updateProduct(productDTO);

        return ResponseEntity.ok("Успешно обновлено");
    }

    @GetMapping("/is-update-product")
    @Operation(summary = "Перевести в состояние обновления")
    public String isUpdateProduct(@RequestParam("id") @NotNull Long id) {
        ProductDTO productDTO = productService.getProductById(id);

        if (productDTO == null) {
            return "redirect:/";
        }

        productDTO.setUpdate(true);
        productService.updateProduct(productDTO);

        return "redirect:/";
    }

    @GetMapping("/cancel-update-product")
    @Operation(summary = "Отмена обновления")
    public String cancelUpdateProduct(@RequestParam("id") @NotNull Long id) {
        ProductDTO productDTO = productService.getProductById(id);

        if (productDTO == null) {
            return "redirect:/";
        }

        productDTO.setUpdate(false);
        productService.updateProduct(productDTO);

        return "redirect:/";
    }

    @Operation(summary = "Удалить")
    @GetMapping("/delete-product")
    public String deleteProduct(@RequestParam("id") @NotNull Long id) {
        productService.deleteProduct(id);
        return "redirect:/";
    }
}
