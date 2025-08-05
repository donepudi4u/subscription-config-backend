package com.example.subscription.controller;

import com.example.subscription.entity.Partner;
import com.example.subscription.service.PartnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/partners")
public class PartnerController {
    @Autowired
    private PartnerService service;

    @GetMapping
    public List<Partner> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Partner> getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Partner create(@RequestBody Partner item) {
        return service.create(item);
    }

    @PutMapping("/{id}")
    public Partner update(@PathVariable Long id, @RequestBody Partner item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}