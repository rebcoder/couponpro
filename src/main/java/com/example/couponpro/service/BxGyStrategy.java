package com.example.couponpro.service;

import com.example.couponpro.entity.*;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class BxGyStrategy implements CouponStrategy {

    @Override
    public boolean isApplicable(Coupon coupon, Cart cart) {
        BxGyRule rule = coupon.getRules().stream()
                .filter(r -> r instanceof BxGyRule)
                .map(r -> (BxGyRule) r)
                .findFirst().orElse(null);

        if (rule == null) return false;

        int totalBuyQty = cart.getItems().stream()
                .filter(i -> rule.getBuyProducts().stream().anyMatch(p -> p.getId().equals(i.getProduct().getId())))
                .mapToInt(CartItem::getQuantity).sum();

        return totalBuyQty >= rule.getBuyQuantity();
    }

    @Override
    public void apply(Coupon coupon, Cart cart) {
        BxGyRule rule = coupon.getRules().stream()
                .filter(r -> r instanceof BxGyRule)
                .map(r -> (BxGyRule) r)
                .findFirst().orElse(null);
        if (rule == null) return;

        int totalBuyQty = cart.getItems().stream()
                .filter(i -> rule.getBuyProducts().stream().anyMatch(p -> p.getId().equals(i.getProduct().getId())))
                .mapToInt(CartItem::getQuantity).sum();

        int applications = Math.min(totalBuyQty / rule.getBuyQuantity(), coupon.getRepetitionLimit());

        // calculate free items
        List<Product> freeProducts = rule.getGetProducts();
        for (Product freeProduct : freeProducts) {
            CartItem item = cart.getItems().stream()
                    .filter(i -> i.getProduct().getId().equals(freeProduct.getId()))
                    .findFirst().orElse(null);
            if (item != null) {
                BigDecimal discount = freeProduct.getPrice()
                        .multiply(BigDecimal.valueOf(rule.getGetQuantity() * applications));
                item.setTotalDiscount(item.getTotalDiscount().add(discount));
            }
        }

        cart.calculateTotals();
    }
}
