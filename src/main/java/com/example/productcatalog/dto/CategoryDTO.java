package com.example.productcatalog.dto;

import com.example.productcatalog.conroller.validated.Create;
import com.example.productcatalog.conroller.validated.Update;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryDTO {
    @Schema(description = "ИД")
    @NotNull(groups = Update.class, message = "ИД не должен быть null")
    private Long id;
    @Schema(description = "Наименование", example = "Телефоны")
    @NotBlank(groups = Create.class, message = "Наименование не должно быть пустым")
    @Size(groups = Create.class, min = 2, max = 64, message = "Наименование должно быть от 2 до 64 символов")
    private String name;
    @Schema(description = "Описание", example = "Мобильные телефоны и смратфоны")
    private String description;
    @Schema(description = "Описание", example = "Мобильные телефоны и смратфоны")
    private boolean isUpdate;
}