package com.petshop.PetShopApp.service;

import com.petshop.PetShopApp.entity.Product;
import com.petshop.PetShopApp.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {


    private final ProductRepository productRepository;

    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> findProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProductById(Long id) {
        productRepository.deleteById(id);
    }
    public List<Product> findTop6Products() {
        // Veritabanından sadece ilk 6 ürünü getirmek için bir "sayfalama" isteği oluşturuyoruz.
        // Sayfa 0 (ilk sayfa), boyut 6.
        return productRepository.findAll(PageRequest.of(0, 6)).getContent();
    }
    // ProductService.java
    public long countProducts() {
        return productRepository.count(); // JpaRepository'nin hazır count() metodunu kullanıyoruz.
    }
}
