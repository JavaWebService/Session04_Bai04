package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product("P001", "Laptop Dell", 15000000, 10));
        products.add(new Product("P002", "Chuột Logitech", 350000, 50));
        products.add(new Product("P003", "Bàn phím cơ", 1200000, 20));
    }

    /*
     * PUT /api/v1/products/{productId}
     * Cập nhật toàn bộ thông tin sản phẩm theo ID.
     */
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product request
    ) {
        Product existingProduct = findProductById(productId);

        if (existingProduct == null) {
            return ResponseEntity
                    .status(404)
                    .body(new MessageResponse(
                            "Không tìm thấy sản phẩm có productId = " + productId
                    ));
        }

        existingProduct.setName(request.getName());
        existingProduct.setPrice(request.getPrice());
        existingProduct.setQuantity(request.getQuantity());

        return ResponseEntity.ok(existingProduct);
    }

    /*
     * DELETE /api/v1/products/{productId}
     * Xóa sản phẩm theo ID.
     */
    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(
            @PathVariable String productId
    ) {
        Product existingProduct = findProductById(productId);

        if (existingProduct == null) {
            return ResponseEntity
                    .status(404)
                    .body(new MessageResponse(
                            "Không tìm thấy sản phẩm có productId = " + productId
                    ));
        }

        products.remove(existingProduct);

        return ResponseEntity.ok(
                new MessageResponse("Đã xóa sản phẩm có productId = " + productId + " thành công.")
        );
    }

    private Product findProductById(String productId) {
        return products.stream()
                .filter(product -> product.getProductId().equalsIgnoreCase(productId))
                .findFirst()
                .orElse(null);
    }

    public static class Product {
        private String productId;
        private String name;
        private double price;
        private int quantity;

        public Product() {
        }

        public Product(String productId, String name, double price, int quantity) {
            this.productId = productId;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    public static class MessageResponse {
        private String message;

        public MessageResponse() {
        }

        public MessageResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}