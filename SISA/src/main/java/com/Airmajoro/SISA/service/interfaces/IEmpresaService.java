package com.Airmajoro.SISA.service.interfaces;

import com.Airmajoro.SISA.dto.EmpresaDTO;
import java.util.List;

public interface IEmpresaService {
    List<EmpresaDTO> obtenerTodasLasEmpresas();
    EmpresaDTO obtenerEmpresaPorCodigo(String codigo);
}
