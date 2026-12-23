package com.java.cmlabs.ekart.repository;

import com.java.cmlabs.ekart.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, Long> {

    @Query(value = "select * from orders where user_id = :customerId", nativeQuery = true)
    List<Orders> getOrdersByCustomerId(Long customerId);
}
