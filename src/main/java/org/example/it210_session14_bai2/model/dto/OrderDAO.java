package org.example.it210_session14_bai2.model.dto;

import org.example.it210_session14_bai2.model.entity.Order;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class OrderDAO {

    /**
     * Tìm kiếm đơn hàng theo ID
     */
    public Order findById(Session session, Long orderId) {
        // Sử dụng find để tương thích với Hibernate 7.x
        return session.find(Order.class, orderId);
    }

    /**
     * Cập nhật thông tin đơn hàng
     */
    public void update(Session session, Order order) {
        // merge giúp cập nhật dữ liệu từ entity vào session/database
        session.merge(order);
    }
}