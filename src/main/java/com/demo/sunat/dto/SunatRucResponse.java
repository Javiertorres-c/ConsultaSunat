package com.demo.sunat.dto;

import com.fasterxml.jackson.annotation.*;

public record SunatRucResponse(
        @JsonProperty("razon_social") String razonSocial,
        @JsonProperty("numero_documento") String numeroDocumento,
        String estado,
        String condicion,
        String direccion,
        String ubigeo,
        String distrito,
        String provincia,
        String departamento,
        @JsonProperty("es_agente_retencion") boolean esAgenteRetencion,
        @JsonProperty("es_buen_contribuyente") boolean esBuenContribuyente
) {
}
