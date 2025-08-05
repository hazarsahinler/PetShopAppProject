package com.petshop.PetShopApp.dto;


import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
public class ShoppingCartDto {

    private List<CartItemDto> items = new ArrayList<>();

    // Sepete yeni bir ürün ekleyen veya mevcut ürünün miktarını artıran metot
    public void addItem(CartItemDto item) {
        for (CartItemDto existingItem : items) {
            if (existingItem.getProductId().equals(item.getProductId())) {
                existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                return;
            }
        }
        items.add(item);
    }

    // Sepetten bir ürünü tamamen kaldıran metot
    public void removeItem(Long productId) {
        items.removeIf(item -> item.getProductId().equals(productId));
    }

    // Sepetteki tüm ürünlerin toplam fiyatını hesaplayan metot
    public BigDecimal getTotal() {
        return items.stream()
                .map(CartItemDto::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Sepetteki toplam ürün sayısını hesaplayan metot
    public int getTotalItems() {
        return items.stream()
                .mapToInt(CartItemDto::getQuantity)
                .sum();
    }
}