package com.rambo.SivangasAgency.controller;

import com.rambo.SivangasAgency.model.RegisterResponse;
import com.rambo.SivangasAgency.model.User;
import com.rambo.SivangasAgency.service.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@ModelAttribute User request) {
        return ResponseEntity.ok(authenticationService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<RegisterResponse> login(@ModelAttribute User request) throws InterruptedException {
        return ResponseEntity.ok(authenticationService.authenticate(request));
    }

    @GetMapping("/admin_only")
    public ResponseEntity<String> check() {
        return ResponseEntity.ok("This is admin");
    }

    @GetMapping("/demo")
    public ResponseEntity<String> demo() {
        return ResponseEntity.ok("This is Secure");
    }


    @GetMapping("/")
    public ResponseEntity<String> testing() {
        return ResponseEntity.ok("Hai This is Manju");
    }
}
