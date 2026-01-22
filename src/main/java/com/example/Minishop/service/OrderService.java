package com.example.Minishop.service;

import com.example.Minishop.entity.Order;
import com.example.Minishop.entity.Product;
import com.example.Minishop.entity.User;
import com.example.Minishop.repository.OrderRepository;
import com.example.Minishop.repository.ProductRepository;
import com.example.Minishop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.weaver.ast.Or;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true) //기본적으로 읽기 전용으로 설정
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    //주분하기
    @Transactional //쓰기 작업이므로 readOnly 해제
    public Long createOrder(Long userId, Long productId, int count) {
        //1. 엔티티 조회
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("상품을 찾을 수 없습니다."));

        //2. 재고 감소(Product 엔티티 내부 로직 실행)
        product.removeStock(count);

        //3. 주문 생성
        Order order = new Order();
        order.setUser(user);
        order.setProduct(product);
        order.setOrderCount(count);
        order.setTotalPrice(product.getPrice() * count);
        order.setOrderDate(LocalDateTime.now());

        //4. 주문 저장
        orderRepository.save(order);

        return order.getId();
        }

    //내 주문내역 조회
    public List<Order> findMyOrders(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));
        return orderRepository.findByUser(user);
    }
}
