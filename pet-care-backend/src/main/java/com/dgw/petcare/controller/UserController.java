package com.dgw.petcare.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dgw.petcare.model.User;
import com.dgw.petcare.request.RegistrationRequest;
import com.dgw.petcare.service.user.UserService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RequestMapping("${spring.application.api.path}/users")
@RestController
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<User> registerUser(@RequestBody RegistrationRequest request) {
        User registeredUser = userService.register(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(registeredUser);
    }


}
