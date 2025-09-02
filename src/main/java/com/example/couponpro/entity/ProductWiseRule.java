package com.example.couponpro.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
@Entity
@Table(name="productwise_rules")
public class ProductWiseRule extends CouponRule {
    @ManyToOne
    private Product product;

    private BigDecimal discountPercent;
}
