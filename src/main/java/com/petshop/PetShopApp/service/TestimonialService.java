package com.petshop.PetShopApp.service;

import com.petshop.PetShopApp.entity.Testimonial;
import com.petshop.PetShopApp.repository.TestimonialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TestimonialService {

    private final TestimonialRepository testimonialRepository;

    public List<Testimonial> findAllTestimonials() {
        return testimonialRepository.findAll();
    }
}