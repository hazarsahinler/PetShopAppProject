package com.petshop.PetShopApp.service;

import com.petshop.PetShopApp.entity.BlogPost;
import com.petshop.PetShopApp.repository.BlogPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BlogPostService {

    private final BlogPostRepository blogPostRepository;

    public List<BlogPost> findAllBlogPosts() {
        return blogPostRepository.findAll();
    }

    public Optional<BlogPost> findBlogPostById(Long id) {
        return blogPostRepository.findById(id);
    } // YENİ METOTLAR
    public BlogPost saveBlogPost(BlogPost blogPost) {
        // Eğer yeni bir yazı ise, oluşturulma tarihini şimdi ayarla
        if(blogPost.getId() == null) {
            blogPost.setCreatedAt(java.time.LocalDateTime.now());
        }
        return blogPostRepository.save(blogPost);
    }

    public void deleteBlogPostById(Long id) {
        blogPostRepository.deleteById(id);
    }

}