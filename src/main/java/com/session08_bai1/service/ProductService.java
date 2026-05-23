package com.session08_bai1.service;

import com.session08_bai1.dto.InspectResult;
import com.session08_bai1.entity.Product;
import com.session08_bai1.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public void stockIn(String sku, Integer quantity, String username, String role) {
        if (!productRepository.findBySku(sku).isPresent()) {
            throw new RuntimeException("Sản phẩm với mã SKU " + sku + " không tồn tại.");
        }
        productRepository.stockIn(sku, quantity);
    }

    public void stockOut(String sku, Integer quantity, String username, String role) {
        Integer currentQuantity = productRepository.getQuantityBySku(sku)
            .orElseThrow(() -> new RuntimeException("Sản phẩm với mã SKU " + sku + " không tồn tại."));
        
        if (currentQuantity < quantity) {
            throw new RuntimeException("Số lượng xuất kho vượt quá số lượng tồn kho hiện có (Hiện có: " 
                + currentQuantity + ", Yêu cầu: " + quantity + ").");
        }
        productRepository.stockOut(sku, quantity);
    }

    public InspectResult inspectInventory(String username, String role) {
        return productRepository.getInspectResult();
    }

    public void deleteProduct(Long id, String username, String role) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Sản phẩm với ID " + id + " không tồn tại.");
        }
        productRepository.deleteById(id);
    }
}
