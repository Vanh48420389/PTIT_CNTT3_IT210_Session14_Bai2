package org.example.it210_session14_bai2.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "status")
    private String status; // Trạng thái: PAID, CANCELLED, PENDING...

    @Column(name = "product_id")
    private Long productId; // ID sản phẩm trong đơn hàng (phục vụ bài hoàn kho)

    @Column(name = "quantity")
    private int quantity; // Số lượng mua (phục vụ bài hoàn kho)

    // Constructors
    public Order() {}

    public Order(String status, Long productId, int quantity) {
        this.status = status;
        this.productId = productId;
        this.quantity = quantity;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}