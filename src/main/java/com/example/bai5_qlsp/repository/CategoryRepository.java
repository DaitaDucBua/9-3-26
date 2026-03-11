package com.example.bai5_qlsp.repository; 

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bai5_qlsp.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}