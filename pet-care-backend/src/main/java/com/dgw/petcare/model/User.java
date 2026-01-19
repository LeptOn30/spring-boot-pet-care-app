package com.dgw.petcare.model;

import com.dgw.petcare.model.enums.Genders;
import com.dgw.petcare.model.enums.Roles;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
public class User {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "First name is required")
  @Size(min = 3, message = "First name must be at least 3 characters long")
  private String firstName;

  @NotBlank(message = "Last name is required")
  @Size(min = 3, message = "Last name must be at least 3 characters long")
  private String lastName;

  private Genders gender;
  private String phoneNumber;

  @Email(message = "Email should be valid")
  @NotBlank(message = "Email is required")
  private String email;

  @NotBlank(message = "Password is required")
  @Size(min = 8, message = "Password must be at least 8 characters long")
  @Size(max = 16, message = "Password must not exceed 16 characters")
  private String password;

  private Roles role;
  private boolean active = true;

  @Transient
  private String specialization;

}
