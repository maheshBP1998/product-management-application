package com.First.Project.ProductManagementSystem.model;

import jakarta.persistence.*;

    @Entity
    @Table(name = "product")
    public class Product {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        private String name;
        private int price;

        // Constructors
        public Product() {
        }

        public Product(String name, int price) {
            this.name = name;
            this.price = price;
        }

        // Getters & Setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(int price) {
            this.price = price;

        }
    }