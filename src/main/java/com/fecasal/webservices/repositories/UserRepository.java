package com.fecasal.webservices.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fecasal.webservices.entities.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
