package com.example.couponpro.service;

import com.example.couponpro.entity.Cart;
import com.example.couponpro.entity.CartWiseRule;
import com.example.couponpro.entity.Coupon;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CartWiseStrategy implements CouponStrategy {

    @Override
    public boolean isApplicable(Coupon coupon, Cart cart) {
        if (coupon.getExpiresAt() != null && coupon.getExpiresAt().isBefore(java.time.Instant.now())) {
            return false;
        }
        CartWiseRule rule = coupon.getRules().stream()
                .filter(r -> r instanceof CartWiseRule)
                .map(r -> (CartWiseRule) r)
                .findFirst().orElse(null);
        if (rule == null) return false;

        BigDecimal cartTotal = cart.getItems().stream()
                .map(i -> i.getProduct().getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return cartTotal.compareTo(rule.getThreshold()) >= 0;
    }

    @Override
    public void apply(Coupon coupon, Cart cart) {
        CartWiseRule rule = coupon.getRules().stream()
                .filter(r -> r instanceof CartWiseRule)
                .map(r -> (CartWiseRule) r)
                .findFirst().orElse(null);
        if (rule == null) return;

        BigDecimal cartTotal = cart.getItems().stream()
                .map(i -> i.getProduct().getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal discountTotal = cartTotal.multiply(rule.getDiscountPercent()).divide(BigDecimal.valueOf(100));

        // distribute proportionally to items
        cart.getItems().forEach(i -> {
            BigDecimal itemTotal = i.getProduct().getPrice().multiply(BigDecimal.valueOf(i.getQuantity()));
            BigDecimal itemDiscount = itemTotal.multiply(rule.getDiscountPercent()).divide(BigDecimal.valueOf(100));
            i.setTotalDiscount(itemDiscount);
        });

        cart.calculateTotals();
    }
}