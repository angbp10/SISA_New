package com.Airmajoro.SISA.service.implementaciones;

import com.Airmajoro.SISA.model.dto.LoginRequest;
import com.Airmajoro.SISA.model.dto.LoginResponse;
import com.Airmajoro.SISA.service.interfaces.ILoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LoginServiceImpl implements ILoginService {

    @Override
    public LoginResponse login(LoginRequest request) {
        log.info("Intentando login para usuario: {}", request.getUsusisusuar());

        if (validateCredentials(request.getUsusisusuar(), request.getUsusisclave())) {
            LoginResponse response = new LoginResponse();
            response.setSuccess(true);
            response.setMessage("Login exitoso");
            response.setUsuario(request.getUsusisusuar());
            return response;
        }

        return new LoginResponse(false, "Credenciales inválidas", null, null, null);
    }

    @Override
    public boolean validateCredentials(String usuario, String password) {
        // Implementar validación real con BD
        return usuario != null && !usuario.isEmpty() &&
                password != null && !password.isEmpty();
    }

    @Override
    public void logout(String usuario) {
        log.info("Usuario {} cerró sesión", usuario);
    }
}