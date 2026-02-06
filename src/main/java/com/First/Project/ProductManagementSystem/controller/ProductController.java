package com.First.Project.ProductManagementSystem.controller;

import com.First.Project.ProductManagementSystem.service.ProductService;
import com.First.Project.ProductManagementSystem.service.ProductServiceImpl;
import com.First.Project.ProductManagementSystem.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;


    @PostMapping("/add")
    public String addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }

    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) {
        return service.deleteProduct(id);
    }

    @PutMapping("/update/{id}")
    public String updateProduct(
            @PathVariable int id,
            @RequestBody Product product) {

        return service.updateProduct(id, product);
    }
}