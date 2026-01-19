package com.dgw.petcare.factory;

import org.springframework.stereotype.Service;

import com.dgw.petcare.model.Admin;
import com.dgw.petcare.repository.AdminRepository;
import com.dgw.petcare.request.RegistrationRequest;
import com.dgw.petcare.service.user.UserAttributesMapper;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class AdminFactory {

  private final AdminRepository adminRepository;
  private final UserAttributesMapper userAttributesMapper;


  public Admin createAdmin(RegistrationRequest request) {
    Admin admin = new Admin();

    userAttributesMapper.setCommomAttributes(request, admin);

    return adminRepository.save(admin);

  }

}
