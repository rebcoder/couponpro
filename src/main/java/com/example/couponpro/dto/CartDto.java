package com.example.couponpro.dto;

import java.util.List;

    public class CartDto {
        public List<CartItemDto> items;

        public static class CartItemDto {
            public Long productId;
            public int quantity;
        }
    }

