package com.example.productcatalog.model;

import com.example.productcatalog.listener.CategoryListener;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Entity
@EntityListeners(CategoryListener.class)
@Table
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Category {
    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    @Size(min = 2, max = 64, message = "Наименование должно быть от 2 до 64 символов")
    @NotBlank(message = "Наименование не должно быть пустым")
    private String name;
    @Column
    private String description;
    @Column(name = "is_update")
    @Builder.Default
    private boolean isUpdate = false;

    @OneToMany(mappedBy = "category", cascade = CascadeType.PERSIST)
    private Set<Product> products;

    public Category(Long id, String name, String description, boolean isUpdate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.isUpdate = isUpdate;
    }

    public Category(Long id) {
        this.id = id;
    }
}