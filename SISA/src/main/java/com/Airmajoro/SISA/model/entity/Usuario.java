package com.Airmajoro.SISA.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario extends BaseEntity {
    private String ususisusuar;
    private String ususisclave;
    private String codempresa;
    private String t01sedeairm;
    private String estado;
    private String email;
}