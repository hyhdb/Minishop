package com.example.Minishop.repository;

import com.example.Minishop.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    //1. 로그인 시 아이디로 회원 정보를 찾기 위해 필요
    Optional<User> findByUsername(String username);

    //2. 회원가입 시 중복 아이디 체크를 위해 존재 여부 확인
    boolean existsByUsername(String username);
}

