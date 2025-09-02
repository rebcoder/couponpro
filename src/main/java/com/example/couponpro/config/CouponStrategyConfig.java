package com.example.couponpro.config;

import com.example.couponpro.entity.CouponType;
import com.example.couponpro.service.BxGyStrategy;
import com.example.couponpro.service.CartWiseStrategy;
import com.example.couponpro.service.CouponStrategy;
import com.example.couponpro.service.ProductWiseStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class CouponStrategyConfig {

    @Bean
    public Map<CouponType, CouponStrategy> strategyMap(
            CartWiseStrategy cartWiseStrategy,
            ProductWiseStrategy productWiseStrategy,
            BxGyStrategy bxGyStrategy
    ) {
        Map<CouponType, CouponStrategy> map = new HashMap<>();
        map.put(CouponType.CART_WISE, cartWiseStrategy);
        map.put(CouponType.PRODUCT_WISE, productWiseStrategy);
        map.put(CouponType.BXGY, bxGyStrategy);
        return map;
    }
}
