package com.mall.product.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mall.product.entity.Category;
import com.mall.product.entity.Product;
import java.util.List;

public interface ProductService {
    Page<Product> listProducts(Integer page, Integer size, Long categoryId, String keyword);
    Product getProduct(Long id);
    void deductStock(Long productId, Integer quantity);
    void rollbackStock(Long productId, Integer quantity);
    List<Category> listCategories();
}
