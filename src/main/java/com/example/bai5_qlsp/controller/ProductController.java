package com.example.bai5_qlsp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.bai5_qlsp.model.Product;
import com.example.bai5_qlsp.service.ProductService;
import com.example.bai5_qlsp.service.CategoryService;
import java.util.List;
import com.example.bai5_qlsp.model.Category;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;
    
    @Autowired
    private CategoryService categoryService;

    // 1. Hiển thị danh sách sản phẩm
    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "product/list"; 
    }

    // 2. Mở form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        // Lấy danh sách danh mục từ database
        List<Category> categories = categoryService.getAllCategories();
        
        // In ra console để kiểm tra xem Java có lấy được dữ liệu không
        System.out.println("Số lượng danh mục tìm thấy: " + categories.size());
        
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categories);
        return "product/add";
    }

    // 3. Mở form chỉnh sửa sản phẩm
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Product product = productService.getProductById(id);
        if (product != null) {
            model.addAttribute("product", product);
            model.addAttribute("categories", categoryService.getAllCategories());
            return "product/edit"; 
        }
        return "redirect:/products";
    }

    // 4. Lưu sản phẩm
    // 4. Lưu sản phẩm
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") Product product) {
        // Kiểm tra nếu category gửi lên bị rỗng (ID = 0 hoặc null) thì set hẳn về null
        if (product.getCategory() != null && product.getCategory().getId() <= 0) {
            product.setCategory(null);
        }
        
        try {
            productService.saveProduct(product);
        } catch (Exception e) {
            // Nếu lỗi, in ra terminal để mình xem nó báo lỗi gì
            System.out.println("LỖI KHI LƯU: " + e.getMessage());
            return "redirect:/products/add?error";
        }
        
        return "redirect:/products";
    }

    // 5. Xóa sản phẩm
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
}