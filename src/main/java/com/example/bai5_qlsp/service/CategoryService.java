package com.example.bai5_qlsp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.bai5_qlsp.model.Category;
import com.example.bai5_qlsp.repository.CategoryRepository;
import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    // Lấy tất cả danh mục (Dùng để hiện danh sách chọn trong trang Add/Edit sản phẩm)
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Lưu danh mục mới
    public void saveCategory(Category category) {
        categoryRepository.save(category);
    }

    // Tìm danh mục theo ID
    public Category getCategoryById(int id) {
        return categoryRepository.findById(id).orElse(null);
    }

    // Xóa danh mục
    public void deleteCategory(int id) {
        categoryRepository.deleteById(id);
    }
}