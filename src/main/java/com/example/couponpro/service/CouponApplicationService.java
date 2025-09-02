package com.example.couponpro.service;

import com.example.couponpro.entity.Cart;
import com.example.couponpro.entity.Coupon;
import com.example.couponpro.entity.CouponType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CouponApplicationService {

    private final Map<CouponType, CouponStrategy> strategyMap;
    private final CouponService couponService;

    public CouponApplicationService(Map<CouponType, CouponStrategy> strategyMap,
                                    CouponService couponService) {
        this.strategyMap = strategyMap;
        this.couponService = couponService;
    }

    public List<Coupon> findApplicableCoupons(Cart cart) {
        List<Coupon> coupons = couponService.findAll();
        return coupons.stream()
                .filter(c -> strategyMap.get(c.getType()).isApplicable(c, cart))
                .toList();
    }

    public void applyCoupon(Long couponId, Cart cart) {
        Coupon coupon = couponService.findById(couponId);
        if (coupon != null) {
            strategyMap.get(coupon.getType()).apply(coupon, cart);
        }
    }
}
