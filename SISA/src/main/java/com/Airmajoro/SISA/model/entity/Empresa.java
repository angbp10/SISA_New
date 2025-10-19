package com.Airmajoro.SISA.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Empresa extends BaseEntity {
    private String codigo;
    private String nombre;
    private String ruc;
    private String representante;
    private String activa;
}