package com.dgw.petcare.factory;

import org.springframework.stereotype.Service;

import com.dgw.petcare.model.Veterinarian;
import com.dgw.petcare.repository.VeterinarianRepository;
import com.dgw.petcare.request.RegistrationRequest;
import com.dgw.petcare.service.user.UserAttributesMapper;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class VeterinarianFactory {

  private final VeterinarianRepository veterinarianRepository;
  private final UserAttributesMapper userAttributesMapper;


  public Veterinarian createVeterinarian(RegistrationRequest request) {
    Veterinarian veterinarian = new Veterinarian();

    userAttributesMapper.setCommomAttributes(request, veterinarian);
    veterinarian.setSpecialization(request.getSpecialization());

    return veterinarianRepository.save(veterinarian);
    
  }

}
