package com.petshop.PetShopApp.controller;


import com.petshop.PetShopApp.entity.User;
import com.petshop.PetShopApp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class AccountController {

    private final UserRepository userRepository;

    @GetMapping("/account")
    public String viewAccount(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        // 1. Spring Security'den principal'ı (kimliği) al. Artık bunun e-posta olduğunu biliyoruz.
        String userIdentifier = authentication.getName(); // .getPrincipal().getUsername() yerine .getName() daha güvenli.

        // 2. Veritabanında KULLANICI ADI YERİNE E-POSTA ile arama yap.
        User user = userRepository.findByEmail(userIdentifier)
                .orElseThrow(() -> new RuntimeException("Oturum açmış kullanıcı veritabanında bulunamadı: " + userIdentifier));

        model.addAttribute("user", user);
        model.addAttribute("pageTitle", "Hesabım");

        return "account";
    }
}