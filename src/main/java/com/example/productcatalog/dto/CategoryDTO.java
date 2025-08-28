package com.example.productcatalog.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDTO {
    private Long id;
    @NotNull(message = "Наименование не должно быть null")
    @NotEmpty(message = "Наименование не должно быть пустым")
    @NotBlank(message = "Наименование не должно быть пустым")
    @Size(min = 2, max = 64, message = "Наименование должно быть от 2 до 64 символов")
    private String name;
    private String description;
    private boolean isUpdate;
}