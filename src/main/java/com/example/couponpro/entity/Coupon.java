package com.example.couponpro.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name="coupons")
public class Coupon {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private CouponType type;

    private Integer repetitionLimit = 1;

    private Instant expiresAt;

    // One-to-many rules
    @OneToMany(mappedBy="coupon", cascade=CascadeType.ALL, orphanRemoval = true)
    private List<CouponRule> rules = new ArrayList<>();
}
