package com.mall.product.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mall.common.result.Result;
import com.mall.product.entity.Category;
import com.mall.product.entity.Product;
import com.mall.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/list")
    public Result<Page<Product>> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "20") Integer size,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword) {
        return Result.ok(productService.listProducts(page, size, categoryId, keyword));
    }

    @GetMapping("/{id}")
    public Result<Product> detail(@PathVariable Long id) {
        return Result.ok(productService.getProduct(id));
    }

    @PutMapping("/{id}/stock/deduct")
    public Result<Void> deductStock(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        productService.deductStock(id, body.get("quantity"));
        return Result.ok();
    }

    @PutMapping("/{id}/stock/rollback")
    public Result<Void> rollbackStock(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        productService.rollbackStock(id, body.get("quantity"));
        return Result.ok();
    }

    @GetMapping("/categories")
    public Result<List<Category>> categories() {
        return Result.ok(productService.listCategories());
    }
}
