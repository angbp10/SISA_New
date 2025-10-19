package com.Airmajoro.SISA.service.implementaciones;

import com.Airmajoro.SISA.service.interfaces.ISedeService;
import com.Airmajoro.SISA.dto.SedeDTO;
import com.Airmajoro.SISA.service.interfaces.ISedeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class SedeServiceImpl implements ISedeService {

    @Override
    public List<SedeDTO> obtenerSedes() {
        log.info("Obteniendo todas las sedes");
        return Arrays.asList(
                new SedeDTO("1", "01", "ATALAYA", "Sede Principal - Atalaya"),
                new SedeDTO("2", "02", "CONTAMANA", "Sede - Contamana"),
                new SedeDTO("3", "03", "LIMA", "Sede - Lima"),
                new SedeDTO("4", "04", "NAZCA", "Sede - Nazca"),
                new SedeDTO("5", "05", "PUCALLPA", "Sede - Pucallpa")
        );
    }

    @Override
    public List<SedeDTO> obtenerSedesPorEmpresa(String codEmpresa) {
        log.info("Obteniendo sedes para empresa: {}", codEmpresa);
        return obtenerSedes(); // Implementar lógica real
    }

    @Override
    public SedeDTO obtenerSedePorId(String id) {
        log.info("Obteniendo sede por ID: {}", id);
        return obtenerSedes().stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}