package com.example.bai5_qlsp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data // Tự tạo Getter/Setter (nhờ thư viện Lombok)
@Entity // Báo cho Java biết đây là một bảng trong Database
public class Category {
    @Id // Khai báo đây là Khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Tự động tăng số (1, 2, 3...)
    private int id;

    @NotBlank(message = "Tên danh mục không được để trống")
    @Column(nullable = false, length = 255)
    private String name;
}