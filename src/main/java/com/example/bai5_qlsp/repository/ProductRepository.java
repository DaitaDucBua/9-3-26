package com.example.bai5_qlsp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.bai5_qlsp.model.Product;
import java.util.List;

@Repository // Đánh dấu đây là tầng Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Tìm kiếm sản phẩm theo tên (nếu sau này bạn muốn làm chức năng Search)
    List<Product> findByNameContainingIgnoreCase(String name);
    
    // Tìm tất cả sản phẩm thuộc về một danh mục cụ thể
    List<Product> findByCategoryId(int categoryId);
}