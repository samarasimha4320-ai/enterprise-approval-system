 package com.company.approvalsystem.security.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return "LOGIN SUCCESS (SECURITY DISABLED)";
    }
}
