package com.example.productcatalog.dto;

import com.example.productcatalog.conroller.validated.Create;
import com.example.productcatalog.conroller.validated.Update;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDTO {
    @Schema(description = "ИД")
    @NotNull(groups = Update.class, message = "ИД не должен быть null")
    private Long id;
    @Schema(description = "Наименование", example = "Galaxy")
    @NotBlank(groups = Create.class, message = "Наименование не должно быть пустым")
    @Size(min = 2, max = 64, groups = Create.class, message = "Наименование должно быть от 2 до 64 символов")
    private String name;
    @Schema(description = "Наименование", example = "Марка телефонов Samsung")
    private String description;
    @Schema(description = "Цена", example = "999")
    @Min(value = 0, groups = Create.class, message = "Цена не может быть отрицательной")
    private double price;
    private String imagePath;
    private LocalDate dateAddToCatalog;
    private boolean isActive;
    private boolean isUpdate;
    @Schema(description = "Категория")
    private CategoryDTO category;

    public boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(boolean active) {
        isActive = active;
    }
}