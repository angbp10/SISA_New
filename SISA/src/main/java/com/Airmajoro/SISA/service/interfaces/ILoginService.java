package com.Airmajoro.SISA.service.interfaces;

import com.Airmajoro.SISA.model.dto.LoginRequest;
import com.Airmajoro.SISA.model.dto.LoginResponse;

public interface ILoginService {
    LoginResponse login(LoginRequest request);
    boolean validateCredentials(String usuario, String password);
    void logout(String usuario);
}
