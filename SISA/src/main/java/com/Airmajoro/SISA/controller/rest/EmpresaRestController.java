package com.Airmajoro.SISA.controller.rest;

import com.Airmajoro.SISA.dto.EmpresaDTO;
import com.Airmajoro.SISA.service.interfaces.IEmpresaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/empresas")
public class EmpresaRestController {

    @Autowired
    private IEmpresaService empresaService;

    @GetMapping
    public ResponseEntity<List<EmpresaDTO>> obtenerTodasLasEmpresas() {
        log.info("GET /api/empresas");
        return ResponseEntity.ok(empresaService.obtenerTodasLasEmpresas());
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<EmpresaDTO> obtenerEmpresaPorCodigo(@PathVariable String codigo) {
        log.info("GET /api/empresas/{}", codigo);
        return ResponseEntity.ok(empresaService.obtenerEmpresaPorCodigo(codigo));
    }
}
