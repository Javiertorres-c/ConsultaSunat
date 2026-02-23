package com.demo.sunat.dto;

import java.time.LocalDateTime;
import java.util.List;

public record CompanyResponse(
        String ruc,
        String razonSocial,
        String estado,
        String condicion,
        String direccion,
        String ubigeo,
        String departamento,
        String provincia,
        String distrito,
        boolean esAgenteRetencion,
        boolean esBuenContribuyente,
        LocalDateTime createdAt,
        List<ConsultaResponse> historial) {}

