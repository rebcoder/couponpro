package com.example.couponpro.service;

import com.example.couponpro.entity.Cart;
import com.example.couponpro.entity.Coupon;
import com.example.couponpro.repo.CouponRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CouponService {
    private final CouponRepository couponRepository;
    public CouponService(CouponRepository couponRepository) { this.couponRepository = couponRepository; }

    public Coupon create(Coupon coupon) { return couponRepository.save(coupon); }
    public List<Coupon> findAll() { return couponRepository.findAll(); }
    public Coupon findById(Long id) { return couponRepository.findById(id).orElse(null); }
    public void delete(Long id) { couponRepository.deleteById(id); }
}