package com.ticket.user.controller;


import com.ticket.user.dto.LoginRequestDTO;
import com.ticket.user.dto.LoginResponseDTO;
import com.ticket.user.dto.SignupRequestDTO;
import com.ticket.user.dto.SignupResponseDTO;
import com.ticket.user.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request){
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDTO> signup(@RequestBody SignupRequestDTO request){
        return ResponseEntity.ok(authService.signup(request));
    }
}
