package edu.co.usta.villavicencio.quiz2ortizrocha.controller;

import edu.co.usta.villavicencio.quiz2ortizrocha.dto.auth.LoginRequest;
import edu.co.usta.villavicencio.quiz2ortizrocha.dto.auth.LoginResponse;
import edu.co.usta.villavicencio.quiz2ortizrocha.security.JwtService;
import edu.co.usta.villavicencio.quiz2ortizrocha.service.AppUserDetailsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final AppUserDetailsService appUserDetailsService;
    private final JwtService jwtService;

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = appUserDetailsService.loadUserByUsername(request.getUsername());
        String token = jwtService.generateToken(userDetails);

        return LoginResponse.builder()
                .token(token)
                .build();
    }
}