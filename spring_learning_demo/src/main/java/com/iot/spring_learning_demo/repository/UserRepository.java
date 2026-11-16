package com.iot.spring_learning_demo.repository;

import com.iot.spring_learning_demo.dto.UserRequest;
import com.iot.spring_learning_demo.entity.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class UserRepository {
    private final Map<String, User> users = new HashMap<>();
    public User saveUser (User user){
        users.put(user.getUsername(), user);
        return user;
    }

    public boolean existsByUsername (String username){
        return users.containsKey(username);
    }

    public boolean existsByEmail (String email){
        for (User user : users.values()){
            if(user.getEmail() != null && user.getEmail().equals(email)){
                return true;
            }
        }
        return false;
    }

}
