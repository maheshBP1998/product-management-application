package com.First.Project.ProductManagementSystem.service;

import java.util.List;

import com.First.Project.ProductManagementSystem.model.Product;
import com.First.Project.ProductManagementSystem.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repo;

    @Override
    public String addProduct(Product product) {
        repo.save(product);
        return "Product Added Successfully";
    }

    @Override
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    @Override
    public String deleteProduct(int id) {
        repo.deleteById(id);
        return "Product Deleted Successfully";
    }
    // 🔵 UPDATE PRODUCT
    @Override
    public String updateProduct(int id, Product product) {

        Product existingProduct = repo.findById(id).orElse(null);

        if (existingProduct == null) {
            return "Product not found";
        }

        existingProduct.setName(product.getName());
        existingProduct.setPrice((int) product.getPrice());

        repo.save(existingProduct);

        return "Product Updated Successfully";
    }
}