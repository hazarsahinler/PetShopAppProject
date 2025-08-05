package com.petshop.PetShopApp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data // @Getter, @Setter, @ToString, @EqualsAndHashCode, @RequiredArgsConstructor birleşimi
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDto {

    private Long productId;
    private String productName;
    private BigDecimal price;
    private int quantity;
    private String imageUrl;

    // Sepetteki bir ürünün toplam fiyatını hesaplayan yardımcı metot
    public BigDecimal getSubtotal() {
        return price.multiply(new BigDecimal(quantity));
    }
}
