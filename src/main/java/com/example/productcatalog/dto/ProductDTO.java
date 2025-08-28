package com.example.productcatalog.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private Long id;
    @NotNull(message = "Наименование не должно быть null")
    @NotEmpty(message = "Наименование не должно быть пустым")
    @NotBlank(message = "Наименование не должно быть пустым")
    @Size(min = 2, max = 64, message = "Наименование должно быть от 2 до 64 символов")
    private String name;
    private String description;
    @Min(value = 0, message = "Цена не может быть отрицательной")
    private double price;
    private String imagePath;
    private LocalDate dateAddToCatalog;
    private boolean isActive;
    private CategoryDTO categoryDTO;
}