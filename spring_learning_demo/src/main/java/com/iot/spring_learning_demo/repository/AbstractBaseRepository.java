package com.iot.spring_learning_demo.repository;

import com.iot.spring_learning_demo.entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class AbstractBaseRepository<T, ID> implements BaseRepository<T, ID> {
    protected final List<T> storage = new ArrayList<>();

    protected abstract ID getId(T entity);
    protected abstract void setId(T entity, ID id);
    protected abstract ID generateId();

    @Override
    public T save(T entity) {
        if (entity == null) return null;

        ID id = getId(entity);

        if (id == null) {
            setId(entity, generateId());
            storage.add(entity);
            return entity;
        }
        for(int i = 0 ;  i < storage.size() ; i++){
            if(Objects.equals(storage.get(i), id)){
                storage.set(i, entity);
                return entity;
            }
        }
        storage.add(entity);
        return entity;
    }

    @Override
    public T findById(ID id) {
        if (id == null) return null;

        for (T entity : storage) {
            if (Objects.equals(id, entity)) {
                return entity;
            }
        }
        return null;
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>();
    }

    @Override
    public void deleteById(ID id) {
        T a = findById(id);
        if (a != null) {
            storage.remove(a);
        }
    }
}
