package com.example.productcatalog.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Product {
    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    @NotBlank(message = "Наименование не должно быть пустым")
    @Size(min = 2, max = 64, message = "Наименование должно быть от 2 до 64 символов")
    private String name;
    @Column
    private String description;
    @Min(value = 0, message = "Цена не может быть отрицательной")
    private double price;
    @Column
    private String imagePath;
    @Column
    @Builder.Default
    private LocalDate dateAddToCatalog = LocalDate.now();
    @Column
    @Builder.Default
    private boolean isActive = true;
    @Builder.Default
    private boolean isUpdate = false;
    @ManyToOne
    @JoinColumn(name = "category_id")
    @JsonIgnore
    private Category category;
}