package com.First.Project.ProductManagementSystem.repository;

import com.First.Project.ProductManagementSystem.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

    public interface ProductRepository extends JpaRepository<Product, Integer>{

    }

