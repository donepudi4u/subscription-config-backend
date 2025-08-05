package com.example.subscription.service;

import com.example.subscription.entity.Partner;
import com.example.subscription.repository.PartnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PartnerService {
    @Autowired
    private PartnerRepository repository;

    public List<Partner> getAll() {
        return repository.findAll();
    }

    public Optional<Partner> getById(Long id) {
        return repository.findById(id);
    }

    public Partner create(Partner item) {
        return repository.save(item);
    }

    public Partner update(Long id, Partner item) {
        item.setId(id);
        return repository.save(item);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}