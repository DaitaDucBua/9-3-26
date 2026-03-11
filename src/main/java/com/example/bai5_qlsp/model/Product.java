package com.example.bai5_qlsp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String name;

    @NotNull(message = "Giá sản phẩm không được để trống")
    @Min(value = 1)
    @Max(value = 9999999)
    private long price;

    @Length(max = 200)
    private String image;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = true) // Cực kỳ quan trọng: nullable = true
    private Category category;
}