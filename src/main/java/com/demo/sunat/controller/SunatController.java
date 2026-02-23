package com.demo.sunat.controller;


import com.demo.sunat.dto.CompanyResponse;
import com.demo.sunat.dto.ConsultaResponse;
import com.demo.sunat.service.SunatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sunat")
public class SunatController {
    private final SunatService sunatService;


    public SunatController(SunatService sunatService) {
        this.sunatService = sunatService;
     }

    @GetMapping("/ruc/{ruc}")
    public ResponseEntity<CompanyResponse> getRuc(@PathVariable String ruc) {
        return ResponseEntity.ok(sunatService.consultarYRegistrar(ruc));
    }


    @GetMapping("/ruc/{ruc}/consultas")
    public ResponseEntity<List<ConsultaResponse>> getHistorial(@PathVariable String ruc) {
        return ResponseEntity.ok(sunatService.obtenerHistorial(ruc));
    }

}
