package com.iot.spring_learning_demo.entity;

public class User {
    private String username;
    private String email;
    private String password;
    private Integer age;
    private String phone;

    public User() {
    }

    public User(String username, String email, String password, Integer age, String phone) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.age = age;
        this.phone = phone;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
