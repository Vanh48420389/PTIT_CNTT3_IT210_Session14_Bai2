package org.example.it210_session14_bai2.service.impl;



import org.example.it210_session14_bai2.model.dto.OrderDAO;
import org.example.it210_session14_bai2.model.dto.ProductDAO;
import org.example.it210_session14_bai2.model.entity.Order;
import org.example.it210_session14_bai2.model.entity.Product;
import org.example.it210_session14_bai2.service.OrderService;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityManagerFactory;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderDAO orderDAO;

    @Autowired
    private ProductDAO productDAO;

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Override
    public void cancelOrder(Long orderId) {
        // Thay thế HibernateUtils bằng cách mượn SessionFactory từ Spring Boot
        SessionFactory sessionFactory = entityManagerFactory.unwrap(SessionFactory.class);
        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Order order = orderDAO.findById(session, orderId);
            if (order == null) {
                throw new Exception("Đơn hàng không tồn tại!");
            }

            order.setStatus("CANCELLED");
            orderDAO.update(session, order);

            Long productId = order.getProductId();
            if (productId == null) {
                throw new Exception("Dữ liệu lỗi: Đơn hàng không chứa mã sản phẩm!");
            }

            Product product = productDAO.findById(session, productId);
            if (product != null) {
                product.setStock(product.getStock() + order.getQuantity());
                productDAO.update(session, product);
            } else {
                throw new Exception("Sản phẩm không tồn tại trong kho!");
            }

            transaction.commit();
            System.out.println("Hủy đơn và hoàn kho thành công!");

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
                System.out.println("Đã Rollback dữ liệu an toàn. Đơn hàng chưa bị hủy.");
            }
            throw new RuntimeException("Lỗi hệ thống: " + e.getMessage());

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
}