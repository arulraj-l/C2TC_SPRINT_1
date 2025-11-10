package com.tnsif.mall.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;

import com.tnsif.mall.entity.Mall;


public interface MallRepository extends JpaRepository<Mall, Long> {
    // You can add custom query methods if needed
}