package com.dgw.petcare.service.user;

import org.springframework.stereotype.Service;

import com.dgw.petcare.factory.UserFactory;
import com.dgw.petcare.model.User;
import com.dgw.petcare.request.RegistrationRequest;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class UserService {

  private final UserFactory userFactory;

  public User register(RegistrationRequest request) {
    return userFactory.createUser(request);
    
  }

}
