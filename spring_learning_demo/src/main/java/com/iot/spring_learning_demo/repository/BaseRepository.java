package com.iot.spring_learning_demo.repository;

import com.iot.spring_learning_demo.entity.Product;

import java.util.List;

public interface BaseRepository <T,ID> {
    T save(T entity);

    T findById(ID id);

    List<T> findAll();

    void deleteById(ID id);
}
