package com.example.couponpro.controller;

import com.example.couponpro.entity.Cart;
import com.example.couponpro.entity.Coupon;
import com.example.couponpro.service.CouponApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apply-coupon")
public class CouponApplyController {

    private final CouponApplicationService couponApplicationService;
    public CouponApplyController(CouponApplicationService couponApplicationService) {
        this.couponApplicationService = couponApplicationService;
    }

    @PostMapping("/applicable")
    public List<Coupon> getApplicable(@RequestBody Cart cart) {
        return couponApplicationService.findApplicableCoupons(cart);
    }

    @PostMapping("/{couponId}")
    public Cart applyCoupon(@PathVariable Long couponId, @RequestBody Cart cart) {
        couponApplicationService.applyCoupon(couponId, cart);
        return cart;
    }
}

