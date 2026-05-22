package com.example.order.controller;

import com.example.order.dto.CartRequestDto;
import com.example.order.entity.CartItem;
import com.example.order.service.CartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    CartService cartService;

    @PostMapping
    public String addToCart(
            @Valid @RequestBody CartRequestDto dto) {

        return cartService.addToCart(dto);
    }

    @PutMapping("/{cartItemId}")
    public String updateCartItem(
            @PathVariable Long cartItemId,
            @RequestParam Integer quantity) {

        return cartService.updateCartItem(cartItemId, quantity);
    }

    @DeleteMapping("/{cartItemId}")
    public String removeCartItem(
            @PathVariable Long cartItemId) {

        return cartService.removeCartItem(cartItemId);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCartByUser(
            @PathVariable Long userId)
    {
        return cartService.getCartByUser(userId);
    }
}


