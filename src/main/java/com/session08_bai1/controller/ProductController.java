package com.session08_bai1.controller;

import com.session08_bai1.dto.InspectResult;
import com.session08_bai1.dto.StockRequest;
import com.session08_bai1.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request) {
        
        productService.stockIn(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Nhập hàng vào kho thành công.");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request) {
        
        productService.stockOut(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Xuất hàng khỏi kho thành công.");
    }

    @GetMapping("/inspect")
    public ResponseEntity<InspectResult> inspectInventory(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {
        
        InspectResult result = productService.inspectInventory(username, role);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @PathVariable("id") Long id) {
        
        productService.deleteProduct(id, username, role);
        return ResponseEntity.ok("Xóa sản phẩm thành công.");
    }
}
