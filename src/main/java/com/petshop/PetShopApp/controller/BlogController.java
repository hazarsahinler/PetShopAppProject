package com.petshop.PetShopApp.controller;

import com.petshop.PetShopApp.service.BlogPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class BlogController {

    private final BlogPostService blogPostService;

    @GetMapping("/blog")
    public String listBlogPosts(Model model) {
        model.addAttribute("pageTitle", "Our Blog");
        model.addAttribute("blogPosts", blogPostService.findAllBlogPosts());
        return "blog"; // blog.html'i hedefler
    }

    // "/blog/{id}" (örn: /blog/1) adresine gelen isteği karşılar
    @GetMapping("/blog/{id}")
    public String blogPostDetail(@PathVariable("id") Long id, Model model) {
        model.addAttribute("blogPost", blogPostService.findBlogPostById(id)
                .orElseThrow(() -> new RuntimeException("Blog post not found!"))); // Bulamazsa hata fırlat
        // Bulunan yazının başlığını sayfa başlığı yapalım
        blogPostService.findBlogPostById(id).ifPresent(post -> model.addAttribute("pageTitle", post.getTitle()));
        return "detail"; // detail.html'i hedefler
    }
}