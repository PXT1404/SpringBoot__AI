package com.iot.spring_learning_demo.service;

import com.iot.spring_learning_demo.dto.UserRequest;
import com.iot.spring_learning_demo.entity.User;
import com.iot.spring_learning_demo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.swing.text.PasswordView;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User createUser (UserRequest user){
        // 1. Kiểm tra username đã tồn tại chưa.
        if(userRepository.existsByUsername(user.username())) {
            throw new RuntimeException("Username " +user.username() + " đã tồn tại.");
        }
        // 2. Kiểm tra email đã tồn tại chưa.
        if(userRepository.existsByEmail(user.email())) {
            throw new RuntimeException("Email " +user.email() + " đã tồn tại.");
        }
        // 3. Hash password bằng BCrypt.
        String hashedPassword = passwordEncoder.encode(user.password());
        // 4. Lưu User vào Database.
        return userRepository.saveUser(toRequest(user));
    }

    private User toRequest (UserRequest request){
        return new User(
                request.username(),
                request.email(),
                request.password(),
                request.age(),
                request.phone());
    }
}
