package com.Airmajoro.SISA.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
    private Long id;
    private String ususisusuar;
    private String email;
    private String codempresa;
    private String estado;
}