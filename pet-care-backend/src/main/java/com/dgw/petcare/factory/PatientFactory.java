package com.dgw.petcare.factory;

import org.springframework.stereotype.Service;

import com.dgw.petcare.model.Patient;
import com.dgw.petcare.repository.PatientRepository;
import com.dgw.petcare.request.RegistrationRequest;
import com.dgw.petcare.service.user.UserAttributesMapper;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class PatientFactory {

  private final PatientRepository patientRepository;
  private final UserAttributesMapper userAttributesMapper;


  public Patient createPatient(RegistrationRequest request) {
    Patient patient = new Patient();

    userAttributesMapper.setCommomAttributes(request, patient);

    return patientRepository.save(patient);

  }

}
