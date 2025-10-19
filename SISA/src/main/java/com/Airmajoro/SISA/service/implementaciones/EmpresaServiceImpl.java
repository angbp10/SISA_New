package com.Airmajoro.SISA.service.implementaciones;

import com.Airmajoro.SISA.dto.EmpresaDTO;
import com.Airmajoro.SISA.service.interfaces.IEmpresaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class EmpresaServiceImpl implements IEmpresaService {

    @Override
    public List<EmpresaDTO> obtenerTodasLasEmpresas() {
        log.info("Obteniendo todas las empresas");
        return Arrays.asList(
                new EmpresaDTO("01", "AIR MAJORO", "12345678"),
                new EmpresaDTO("02", "AIR MAJORO SELVA", "87654321")
        );
    }

    @Override
    public EmpresaDTO obtenerEmpresaPorCodigo(String codigo) {
        log.info("Obteniendo empresa por código: {}", codigo);
        return obtenerTodasLasEmpresas().stream()
                .filter(e -> e.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);
    }
}
