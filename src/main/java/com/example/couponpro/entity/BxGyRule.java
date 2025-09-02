package com.example.couponpro.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
@Entity
@Table(name="bxgy_rules")
public class BxGyRule extends CouponRule {
    @ManyToMany
    @JoinTable(name="bxgy_buy_products",
            joinColumns=@JoinColumn(name="rule_id"),
            inverseJoinColumns=@JoinColumn(name="product_id"))
    private List<Product> buyProducts = new ArrayList<>();

    @ManyToMany
    @JoinTable(name="bxgy_get_products",
            joinColumns=@JoinColumn(name="rule_id"),
            inverseJoinColumns=@JoinColumn(name="product_id"))
    private List<Product> getProducts = new ArrayList<>();

    private int buyQuantity;
    private int getQuantity;
}