package com.fecasal.webservices.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fecasal.webservices.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
