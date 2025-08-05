package com.petshop.PetShopApp.controller;


import com.petshop.PetShopApp.dto.ShoppingCartDto;
import com.petshop.PetShopApp.service.ShoppingCartService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalControllerAdvice {

    private final ShoppingCartService shoppingCartService;

    // Bu metot, herhangi bir Controller metodu çalışmadan önce çalışır
    // ve "shoppingCart" nesnesini tüm modellere otomatik olarak ekler.
    @ModelAttribute("shoppingCart")
    public ShoppingCartDto populateShoppingCart(HttpSession session) {
        return shoppingCartService.getCart(session);
    }
}