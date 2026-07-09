package com.supdevinci.ecommerce_backoffice.repositories;

import com.supdevinci.ecommerce_backoffice.models.Order;
import com.supdevinci.ecommerce_backoffice.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
