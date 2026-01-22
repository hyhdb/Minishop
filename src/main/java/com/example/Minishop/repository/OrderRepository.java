package com.example.Minishop.repository;

import com.example.Minishop.entity.Order;
import com.example.Minishop.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    //특정 사용자의 주문 내역만 조회하는 기능
    List<Order> findByUser(User user);
}
