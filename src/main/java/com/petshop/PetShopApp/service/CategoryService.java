package com.petshop.PetShopApp.service;

import com.petshop.PetShopApp.entity.Category;
import com.petshop.PetShopApp.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> findAllCategories() {
        return categoryRepository.findAll();
    }

    public Optional<Category> findById(Long id) { // YENİ METOT
        return categoryRepository.findById(id);
    }

    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }

    public void deleteById(Long id) { // YENİ METOT
        categoryRepository.deleteById(id);
    }
}