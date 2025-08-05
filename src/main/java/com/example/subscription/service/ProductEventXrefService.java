package com.example.subscription.service;

import com.example.subscription.entity.ProductEventXref;
import com.example.subscription.repository.ProductEventXrefRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductEventXrefService {
    @Autowired
    private ProductEventXrefRepository repository;

    public List<ProductEventXref> getAll() {
        return repository.findAll();
    }

    public Optional<ProductEventXref> getById(Long id) {
        return repository.findById(id);
    }

    public ProductEventXref create(ProductEventXref item) {
        return repository.save(item);
    }

    public ProductEventXref update(Long id, ProductEventXref item) {
        item.setId(id);
        return repository.save(item);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}