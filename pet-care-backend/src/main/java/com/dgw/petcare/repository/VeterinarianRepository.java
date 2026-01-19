package com.dgw.petcare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dgw.petcare.model.Veterinarian;


public interface VeterinarianRepository extends JpaRepository<Veterinarian, Long>{

}
