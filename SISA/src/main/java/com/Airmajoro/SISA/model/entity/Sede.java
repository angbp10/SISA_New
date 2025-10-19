package com.Airmajoro.SISA.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sede extends BaseEntity {
    private String codregistro;
    private String nombrecorto;
    private String nombredescri;
    private String ubicacion;
    private String activa;
}