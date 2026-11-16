package com.iot.beanlifecycle.controller;

import com.iot.beanlifecycle.dto.CartItem;
import com.iot.beanlifecycle.dto.CartRequest;
import com.iot.beanlifecycle.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;


    public CartController(CartService cartService) {
        this.cartService = cartService;
    }
    @PostMapping("/items")
    public ResponseEntity<String> addItem(
            @RequestBody CartRequest cartRequest
            ){
        cartService.addProductToCart(cartRequest);
        return ResponseEntity.ok("Da them san pham cho user " + cartRequest.userId());
    }
    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart (
            @PathVariable Long userId
    ){
        return ResponseEntity.ok(cartService.getCart(userId));
    }
}
