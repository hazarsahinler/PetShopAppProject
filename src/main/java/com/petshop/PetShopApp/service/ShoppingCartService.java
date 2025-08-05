package com.petshop.PetShopApp.service;


import com.petshop.PetShopApp.dto.CartItemDto;
import com.petshop.PetShopApp.dto.ShoppingCartDto;
import com.petshop.PetShopApp.entity.Product;
import com.petshop.PetShopApp.repository.ProductRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ShoppingCartService {

    private static final String CART_SESSION_KEY = "shoppingCart";

    private final ProductRepository productRepository;

    // Mevcut session'dan sepeti al, eğer yoksa yeni bir sepet oluşturup session'a ekle.
    public ShoppingCartDto getCart(HttpSession session) {
        ShoppingCartDto cart = (ShoppingCartDto) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new ShoppingCartDto();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    // Session'daki sepeti güncelleyen metot
    private void updateCart(HttpSession session, ShoppingCartDto cart) {
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    // Sepete ürün ekleme
    public void addProductToCart(Long productId, int quantity, HttpSession session) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Ürün bulunamadı: " + productId));

        ShoppingCartDto cart = getCart(session);

        CartItemDto cartItem = new CartItemDto(
                product.getId(),
                product.getName(),
                product.getPrice(),
                quantity,
                product.getImageUrl()
        );

        cart.addItem(cartItem);
        updateCart(session, cart);
    }

    // Sepetten ürün silme
    public void removeProductFromCart(Long productId, HttpSession session) {
        ShoppingCartDto cart = getCart(session);
        cart.removeItem(productId);
        updateCart(session, cart);
    }
}