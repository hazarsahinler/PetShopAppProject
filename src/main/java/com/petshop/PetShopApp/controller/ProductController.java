package com.petshop.PetShopApp.controller;

import com.petshop.PetShopApp.entity.Product;
import com.petshop.PetShopApp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("pageTitle", "Our Products");
        model.addAttribute("products", productService.findAllProducts());
        return "product";
    }
    // --- YENİ METOT ---
    @GetMapping("/{id}")
    public String productDetail(@PathVariable("id") Long id, Model model) {
        Product product = productService.findProductById(id)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı!"));

        model.addAttribute("product", product);
        model.addAttribute("pageTitle", product.getName());
        return "product-detail"; // Bu HTML dosyasını oluşturacağız
    }
}