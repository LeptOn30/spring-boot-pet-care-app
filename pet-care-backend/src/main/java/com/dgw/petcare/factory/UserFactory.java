package com.dgw.petcare.factory;

import com.dgw.petcare.model.User;
import com.dgw.petcare.request.RegistrationRequest;


public interface UserFactory {
  public User createUser(RegistrationRequest request);

}
