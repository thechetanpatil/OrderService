package com.java.cmlabs.ekart.repository;

import com.java.cmlabs.ekart.entity.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemsRepository extends JpaRepository<OrderItems, Long> {
}
