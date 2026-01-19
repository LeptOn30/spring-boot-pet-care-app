package com.dgw.petcare.request;

import com.dgw.petcare.model.enums.Genders;
import com.dgw.petcare.model.enums.Roles;

import lombok.Data;


@Data
public class RegistrationRequest {

  private Long id;
  private String firstName;
  private String lastName;
  private Genders gender;
  private String phoneNumber;
  private String email;
  private String password;
  private Roles role;
  private boolean active = true;
  private String specialization;

}
