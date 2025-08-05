package com.petshop.PetShopApp.controller;

import com.petshop.PetShopApp.service.PetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ServiceController {

    private final PetService petService;

    @GetMapping("/service")
    public String listServices(Model model) {
        model.addAttribute("pageTitle", "Our Services");
        model.addAttribute("services", petService.findAllServices());
        return "service";
    }
}