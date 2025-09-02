package com.example.couponpro.dto;

import com.example.couponpro.entity.CouponType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class CreateCouponRequest {
    public String name;
    public CouponType type;
    public Integer repetitionLimit;
    public Instant expiresAt;
    public CartWiseRuleDto cartRule;
    public List<ProductWiseRuleDto> productRules;
    public BxGyRuleDto bxgyRule;

    public static class CartWiseRuleDto {
        public Double threshold;
        public Double discountPercent;
    }
    public static class ProductWiseRuleDto {
        public Long productId;
        public Double discountPercent;
    }
    public static class BxGyRuleDto {
        public List<Long> buyProductIds;
        public List<Long> getProductIds;
        public int buyQuantity;
        public int getQuantity;
    }
}

