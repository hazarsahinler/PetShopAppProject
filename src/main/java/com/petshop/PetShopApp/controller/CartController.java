package com.petshop.PetShopApp.controller;


import com.petshop.PetShopApp.dto.ShoppingCartDto;
import com.petshop.PetShopApp.service.ShoppingCartService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class CartController {

    private final ShoppingCartService shoppingCartService;

    // Sepet sayfasını göster
    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model) {
        ShoppingCartDto cart = shoppingCartService.getCart(session);
        model.addAttribute("cart", cart);
        model.addAttribute("pageTitle", "Alışveriş Sepeti");
        return "cart"; // Bu HTML dosyasını oluşturacağız
    }

    @PostMapping("/cart/add/{productId}")
    public String addToCart(@PathVariable("productId") Long productId,
                            @RequestParam(value = "quantity", defaultValue = "1") int quantity,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) { // RedirectAttributes parametresini ekle

        shoppingCartService.addProductToCart(productId, quantity, session);

        // Yönlendirmeden sonra gösterilecek mesajı ekle
        redirectAttributes.addFlashAttribute("successMessage", "Ürün başarıyla sepete eklendi!");

        return "redirect:/products";
    }

    // Sepetten ürün çıkar
    @GetMapping("/cart/remove/{productId}")
    public String removeFromCart(@PathVariable("productId") Long productId,
                                 HttpSession session) {
        shoppingCartService.removeProductFromCart(productId, session);
        return "redirect:/cart";
    }
}