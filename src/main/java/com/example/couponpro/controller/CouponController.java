package com.example.couponpro.controller;

import com.example.couponpro.dto.CreateCouponRequest;
import com.example.couponpro.entity.Coupon;
import com.example.couponpro.service.CouponService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/coupons")
public class CouponController {

    private final CouponService couponService;
    public CouponController(CouponService couponService) { this.couponService = couponService; }

    @PostMapping
    public Coupon createCoupon(@RequestBody CreateCouponRequest request) {
        // Mapping DTO to entity is minimal here for brevity
        Coupon coupon = new Coupon();
        coupon.setName(request.name);
        coupon.setType(request.type);
        coupon.setRepetitionLimit(request.repetitionLimit);
        coupon.setExpiresAt(request.expiresAt);
        return couponService.create(coupon);
    }

    @GetMapping
    public List<Coupon> getAllCoupons() { return couponService.findAll(); }

    @GetMapping("/{id}")
    public Coupon getCoupon(@PathVariable Long id) { return couponService.findById(id); }

    @DeleteMapping("/{id}")
    public void deleteCoupon(@PathVariable Long id) { couponService.delete(id); }
}
