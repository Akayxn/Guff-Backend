package com.akayxn.guff.controller;

import com.akayxn.guff.dto.AuthResponse;
import com.akayxn.guff.dto.SignInRequestDto;
import com.akayxn.guff.dto.SignUpRequestDto;
import com.akayxn.guff.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody SignUpRequestDto request){

        return new ResponseEntity<>(authService.register(request),HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody SignInRequestDto request){
        return new ResponseEntity<>(authService.login(request),HttpStatus.OK);
    }
}
