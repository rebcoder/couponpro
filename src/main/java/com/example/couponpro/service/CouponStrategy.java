package com.example.couponpro.service;

import com.example.couponpro.entity.Cart;
import com.example.couponpro.entity.Coupon;

public interface CouponStrategy {
    boolean isApplicable(Coupon coupon, Cart cart);
    void apply(Coupon coupon, Cart cart);
}
