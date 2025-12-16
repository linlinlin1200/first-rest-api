package com.example.firstrestapi.product.repository;

import com.example.firstrestapi.product.domain.Product;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ProductRepository {

    private final Map<Long, Product> database = new HashMap<>();

    public Product save(Product product) {
        Long id = setId(product);
        database.put(id, product);
        return product;
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(database.get(id));
    }

    public List<Product> findAll() {
        return new ArrayList<>(database.values());
    }

    public void deleteById(Long id) {
        database.remove(id);
    }

    private Long setId(Product product) {
        if (product.getId() == null) {
            Long id = (long) (database.size() + 1);
            product.setId(id);
            return id;
        }
        return product.getId();
    }
}