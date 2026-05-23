package com.session08_bai1;

import com.session08_bai1.entity.Product;
import com.session08_bai1.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Session08Bai1Application {

    public static void main(String[] args) {
        SpringApplication.run(Session08Bai1Application.class, args);
    }

    @Bean
    public CommandLineRunner initData(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                Product p1 = new Product(null, "IPHONE15", "iPhone 15 Pro Max", 100, 1000.0);
                Product p2 = new Product(null, "MACBOOK", "MacBook Pro M3", 50, 2000.0);
                productRepository.save(p1);
                productRepository.save(p2);
            }
        };
    }
}
