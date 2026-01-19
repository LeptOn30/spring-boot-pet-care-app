package com.dgw.petcare.factory;

import org.springframework.stereotype.Component;

import com.dgw.petcare.model.User;
import com.dgw.petcare.repository.UserRepository;
import com.dgw.petcare.request.RegistrationRequest;

import lombok.RequiredArgsConstructor;


@Component
@RequiredArgsConstructor
// A simple factory that delegates user creation to specific factories based on user role ...
//
public class SimpleUserFactory implements UserFactory {

  private final UserRepository userRepository;
  private final AdminFactory adminFactory;
  private final VeterinarianFactory veterinarianFactory;
  private final PatientFactory patientFactory;


  @Override
  public User createUser(RegistrationRequest request) {

    if (userRepository.existsByEmail(request.getEmail())) {
      throw new IllegalArgumentException("User with email " + request.getEmail() + " already exists.");
    }

    switch (request.getRole()) {
      case ADMIN -> {
          return adminFactory.createAdmin(request);
          }

      case VETERINARIAN -> {
          return veterinarianFactory.createVeterinarian(request);
          }

      case PATIENT -> {
          return patientFactory.createPatient(request);
          }

      default -> throw new IllegalArgumentException("Invalid user type: " + request.getRole());
    }

  }

}
