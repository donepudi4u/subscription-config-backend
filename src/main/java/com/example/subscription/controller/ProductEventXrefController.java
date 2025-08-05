package com.example.subscription.controller;

import com.example.subscription.entity.ProductEventXref;
import com.example.subscription.service.ProductEventXrefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productEventXrefs")
public class ProductEventXrefController {
    @Autowired
    private ProductEventXrefService service;

    @GetMapping
    public List<ProductEventXref> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Optional<ProductEventXref> getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ProductEventXref create(@RequestBody ProductEventXref item) {
        return service.create(item);
    }

    @PutMapping("/{id}")
    public ProductEventXref update(@PathVariable Long id, @RequestBody ProductEventXref item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}