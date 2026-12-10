package com.fecasal.webservices.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fecasal.webservices.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{

}
