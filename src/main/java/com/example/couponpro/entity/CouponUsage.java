package com.example.couponpro.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "coupon_usage")
public class CouponUsage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "coupon_id", nullable = false)
    private Coupon coupon;

    @Column(nullable = false)
    private String userId; // can be UUID or String depending on your auth system

    @Column(nullable = false)
    private Integer timesUsed = 0;

    // getters and setters
}
