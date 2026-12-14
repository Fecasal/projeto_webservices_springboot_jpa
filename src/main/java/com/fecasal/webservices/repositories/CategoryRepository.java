package com.fecasal.webservices.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fecasal.webservices.entities.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{

}
