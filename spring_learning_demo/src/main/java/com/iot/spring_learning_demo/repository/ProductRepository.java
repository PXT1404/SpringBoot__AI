package com.iot.spring_learning_demo.repository;

import com.iot.spring_learning_demo.entity.Product;
import org.springframework.stereotype.Repository;
import org.yaml.snakeyaml.events.Event;

import java.util.*;

@Repository
public class ProductRepository extends AbstractBaseRepository<Product, Long> {
    private long seqyenceId = 0L;
    @Override
    protected Long getId(Product entity) {
        return entity.getId();
    }

    @Override
    protected void setId(Product entity, Long aLong) {
        entity.setId(aLong);
    }

    @Override
    protected Long generateId() {
        return ++seqyenceId;
    }

//    private Long nextId = 1L;
//
//    public List<Product> findAll(){
//        return  new ArrayList<>(products.values());
//    }
//
//    public boolean existsById(Long id) {
//        return products.containsKey(id);
//    }
//
//    public Optional <Product> findById (Long id){
//        return Optional.ofNullable(products.get(id));
//    }
//
//    public Product save (Product product){
//        if (product.getId() == null){
//            product.setId(nextId++);
//        }
//        products.put(product.getId(),product);
//        return product;
//    }
//
//    public void deleteById (Long id){
//        findById(id);
//        products.remove(id);
//    }


}
