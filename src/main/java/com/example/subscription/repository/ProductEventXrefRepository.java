package com.example.subscription.repository;

import com.example.subscription.entity.ProductEventXref;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductEventXrefRepository extends JpaRepository<ProductEventXref, Long> {
}