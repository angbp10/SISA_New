package com.Airmajoro.SISA.model.dto;

import com.Airmajoro.SISA.dto.UsuarioDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private boolean success;
    private String message;
    private String usuario;
    private String token;
    private UsuarioDTO usuarioDTO;
}
