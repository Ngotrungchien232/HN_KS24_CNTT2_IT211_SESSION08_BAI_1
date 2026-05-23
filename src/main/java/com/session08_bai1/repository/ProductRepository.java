package com.session08_bai1.repository;

import com.session08_bai1.dto.InspectResult;
import com.session08_bai1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    @Query("SELECT p.quantity FROM Product p WHERE p.sku = :sku")
    Optional<Integer> getQuantityBySku(@Param("sku") String sku);

    @Transactional
    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity + :quantity WHERE p.sku = :sku")
    int stockIn(@Param("sku") String sku, @Param("quantity") Integer quantity);

    @Transactional
    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :quantity WHERE p.sku = :sku")
    int stockOut(@Param("sku") String sku, @Param("quantity") Integer quantity);

    @Query("SELECT new com.session08_bai1.dto.InspectResult(" +
           "COALESCE(SUM(p.quantity), 0L), " +
           "COALESCE(SUM(p.quantity * p.price), 0.0)) " +
           "FROM Product p")
    InspectResult getInspectResult();
}
