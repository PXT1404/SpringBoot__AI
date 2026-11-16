package com.iot.beanlifecycle.service;

import com.iot.beanlifecycle.dto.CartItem;
import com.iot.beanlifecycle.dto.CartRequest;
import com.iot.beanlifecycle.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    private final CartRepository cartRepository;


    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public void addProductToCart (CartRequest cartRequest){
        CartItem cartItem = new CartItem(cartRequest.productId(), cartRequest.quantity());
        cartRepository.addItem(cartRequest.userId(), cartItem);
    }

    public List<CartItem> getCart (Long userId){
        return cartRepository.getItemsByUserId(userId);
    }
}
