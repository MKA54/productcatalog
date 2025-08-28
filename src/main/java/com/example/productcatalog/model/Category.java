package com.example.productcatalog.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.Where;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    @Size(min = 2, max = 64, message = "Наименование должно быть от 2 до 64 символов")
    @NotNull(message = "Наименование не должно быть null")
    @NotEmpty(message = "Наименование не должно быть пустым")
    @NotBlank(message = "Наименование не должно быть пустым")
    private String name;
    @Column
    private String description;
    @Column(name = "is_update")
    @Builder.Default
    private boolean isUpdate = false;

    @OneToMany(mappedBy = "category")
    private List<Product> products;

    public Category(Long id, String name, String description, boolean isUpdate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.isUpdate = isUpdate;
    }
}