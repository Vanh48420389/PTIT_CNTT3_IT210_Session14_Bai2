package org.example.it210_session14_bai2.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "stock")
    private int stock; // Số lượng tồn kho

    // Constructors
    public Product() {}
    public Product(int stock) { this.stock = stock; }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}