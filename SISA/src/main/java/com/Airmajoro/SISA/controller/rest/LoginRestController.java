package com.Airmajoro.SISA.controller.rest;

import com.Airmajoro.SISA.model.dto.LoginRequest;
import com.Airmajoro.SISA.model.dto.LoginResponse;
import com.Airmajoro.SISA.service.interfaces.ILoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/auth")
public class LoginRestController {

    @Autowired
    private ILoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        log.info("POST /api/auth/login - Usuario: {}", request.getUsusisusuar());
        LoginResponse response = loginService.login(request);
        return new ResponseEntity<>(response, response.isSuccess() ? HttpStatus.OK : HttpStatus.UNAUTHORIZED);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestParam String usuario) {
        log.info("POST /api/auth/logout - Usuario: {}", usuario);
        loginService.logout(usuario);
        return ResponseEntity.ok("Logout exitoso");
    }
}