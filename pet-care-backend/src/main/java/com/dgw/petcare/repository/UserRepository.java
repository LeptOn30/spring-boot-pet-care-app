package com.dgw.petcare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dgw.petcare.model.User;


public interface UserRepository extends JpaRepository<User, Long>{

  boolean existsByEmail(String email);

}
