package com.example.couponpro.service;

import com.example.couponpro.entity.Cart;
import com.example.couponpro.entity.CartItem;
import com.example.couponpro.entity.Coupon;
import com.example.couponpro.entity.ProductWiseRule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ProductWiseStrategy implements CouponStrategy {

    @Override
    public boolean isApplicable(Coupon coupon, Cart cart) {
        return coupon.getRules().stream()
                .filter(r -> r instanceof ProductWiseRule)
                .map(r -> (ProductWiseRule) r)
                .anyMatch(rule -> cart.getItems().stream()
                        .anyMatch(item -> item.getProduct().getId().equals(rule.getProduct().getId())));
    }

    @Override
    public void apply(Coupon coupon, Cart cart) {
        for (CartItem item : cart.getItems()) {
            for (ProductWiseRule rule : coupon.getRules().stream()
                    .filter(r -> r instanceof ProductWiseRule)
                    .map(r -> (ProductWiseRule) r)
                    .toList()) {

                if (item.getProduct().getId().equals(rule.getProduct().getId())) {
                    BigDecimal discount = item.getProduct().getPrice()
                            .multiply(BigDecimal.valueOf(item.getQuantity()))
                            .multiply(rule.getDiscountPercent())
                            .divide(BigDecimal.valueOf(100));
                    item.setTotalDiscount(discount);
                }
            }
        }
        cart.calculateTotals();
    }
}