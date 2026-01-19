package com.dgw.petcare.service.user;

import org.springframework.stereotype.Component;

import com.dgw.petcare.model.User;
import com.dgw.petcare.request.RegistrationRequest;


@Component
public class UserAttributesMapper {

  public void setCommomAttributes(RegistrationRequest source, User target) {
    target.setFirstName(source.getFirstName());
    target.setLastName(source.getLastName());
    target.setGender(source.getGender());
    target.setPhoneNumber(source.getPhoneNumber());
    target.setEmail(source.getEmail());
    target.setPassword(source.getPassword());
    target.setRole(source.getRole());
    target.setActive(source.isActive());

  }

}
