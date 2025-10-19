package com.Airmajoro.SISA.service.interfaces;

import com.Airmajoro.SISA.dto.SedeDTO;
import java.util.List;

public interface ISedeService {
    List<SedeDTO> obtenerSedes();
    List<SedeDTO> obtenerSedesPorEmpresa(String codEmpresa);
    SedeDTO obtenerSedePorId(String id);
}
