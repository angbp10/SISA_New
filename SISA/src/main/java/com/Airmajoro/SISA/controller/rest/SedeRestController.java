package com.Airmajoro.SISA.controller.rest;

import com.Airmajoro.SISA.dto.SedeDTO;
import com.Airmajoro.SISA.service.interfaces.ISedeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/sedes")
public class SedeRestController {

    @Autowired
    private ISedeService sedService;

    @GetMapping
    public ResponseEntity<List<SedeDTO>> obtenerSedes() {
        log.info("GET /api/sedes");
        return ResponseEntity.ok(sedService.obtenerSedes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SedeDTO> obtenerSedePorId(@PathVariable String id) {
        log.info("GET /api/sedes/{}", id);
        return ResponseEntity.ok(sedService.obtenerSedePorId(id));
    }

    @GetMapping("/empresa/{codEmpresa}")
    public ResponseEntity<List<SedeDTO>> obtenerSedesPorEmpresa(@PathVariable String codEmpresa) {
        log.info("GET /api/sedes/empresa/{}", codEmpresa);
        return ResponseEntity.ok(sedService.obtenerSedesPorEmpresa(codEmpresa));
    }
}
