package com.iot.beanlifecycle.repository;

import com.iot.beanlifecycle.dto.CartItem;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
@Repository
public class CartRepository {
    private final Map<Long, List<CartItem>> database = new ConcurrentHashMap<>();

    public void addItem(Long userId, CartItem item){
        database.computeIfAbsent(userId, k -> new ArrayList<>()).add(item);
    }

    public List<CartItem> getItemsByUserId(Long userId){
        return database.getOrDefault(userId, new ArrayList<>());
    }
}
