package com.example.couponpro.dto;

import java.math.BigDecimal;

public class ApplyCouponResponse {
    public CartDto updatedCart;
    public BigDecimal totalDiscount;
    public BigDecimal finalPrice;
}
