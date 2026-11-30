package com.iot.collection_generics;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
    Map<Long, Integer> inventory = new HashMap<>();

    public boolean add (Long id, Integer quantity){
       if (id == null || quantity < 0) return false;
       inventory.put(id, quantity);
       return true;
    }

    public Integer getQuantity(Long id){
        if (id == null) return null;

        return inventory.get(id);
    }

    public boolean exists (Long id){
        if(getQuantity(id)== null) return false;

        return inventory.containsKey(id);
    }

    public boolean increaseStock (Long id, Integer amount){
        if(id == null || amount < 0) return false;
        inventory.put(id, getQuantity(id) + amount);
        return true;
    }

    public boolean decreaseStock(Long id, int amount) {
        if(id == null || amount < 0) return false;
        if(getQuantity(id) < amount) return false;
        inventory.put(id, getQuantity(id) - amount);
        return true;
    }
    public Map<Long, Integer> getAll (){
        return new HashMap<>(inventory);
    }
}
