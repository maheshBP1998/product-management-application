package com.First.Project.ProductManagementSystem.service;

import com.First.Project.ProductManagementSystem.model.Product;

import java.util.List;

    public interface ProductService {

        String addProduct(Product product);

        List<Product> getAllProducts();

        String deleteProduct(int id);

        String updateProduct(int id, Product product);

    }

