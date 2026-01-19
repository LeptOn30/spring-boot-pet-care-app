package com.dgw.petcare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dgw.petcare.model.Patient;


public interface PatientRepository extends JpaRepository<Patient, Long>{

}
