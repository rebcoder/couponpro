package com.example.couponpro.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name="cartwise_rules")
public class CartWiseRule extends CouponRule {
    private BigDecimal threshold;
    private BigDecimal discountPercent; // e.g., 10%
}
