package com.example.Minishop.repository;

import com.example.Minishop.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    //기본 CRUD(save, findById, findAll, delete)가 자동으로 제공
}
