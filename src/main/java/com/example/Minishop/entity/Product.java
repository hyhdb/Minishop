package com.example.Minishop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int price;
    private int stock; //재고 수량

    //[비즈니스 로직] 재고 감소
    public void removeStock(int quantity) {
        int restStock = this.stock - quantity;
        if (restStock < 0) {
            throw new RuntimeException("재고가 부족합니다."); //재고 부족 예외 처리
        }
        this.stock = stock;
    }

    //[비즈니스 로직] 재고 복구 (주문 취소 시 필요)
    public void addStock(int quantity) {
        this.stock = stock;
    }
}
