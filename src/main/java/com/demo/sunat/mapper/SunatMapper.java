package com.demo.sunat.mapper;

import com.demo.sunat.dto.CompanyResponse;
import com.demo.sunat.dto.ConsultaResponse;
import com.demo.sunat.dto.SunatRucResponse;
import com.demo.sunat.entity.Company;
import com.demo.sunat.entity.Consulta;
import com.demo.sunat.enums.CondicionDomicilio;
import com.demo.sunat.enums.EstadoContribuyente;

import java.util.Collections;
import java.util.List;

public class SunatMapper {

    public static Company toEntity(SunatRucResponse dto) {
        Company company = new Company();
        updateEntity(company, dto);
        return company;
    }



    public static void updateEntity(Company company, SunatRucResponse dto) {
        company.setRuc(dto.numeroDocumento());
        company.setRazonSocial(dto.razonSocial());
        company.setEstado(EstadoContribuyente.fromString(dto.estado()));
        company.setCondicion(CondicionDomicilio.fromString(dto.condicion()));
        company.setDireccion(dto.direccion());
        company.setUbigeo(dto.ubigeo());
        company.setDepartamento(dto.departamento());
        company.setProvincia(dto.provincia());
        company.setDistrito(dto.distrito());
        company.setEsAgenteRetencion(dto.esAgenteRetencion());
        company.setEsBuenContribuyente(dto.esBuenContribuyente());

    }


    public static ConsultaResponse toConsultaResponse(Consulta entity) {
        return new ConsultaResponse(
                entity.getId(),
                entity.getRucConsultado(),
                entity.getResultado().name(),
                entity.getMensajeError(),
                entity.getProviderStatusCode(),
                entity.getCreatedAt()
        );
    }

    public static CompanyResponse toCompanyResponse(Company entity) {
        List<ConsultaResponse> historial = entity.getConsultas() != null
                ? entity.getConsultas().stream().map(SunatMapper::toConsultaResponse).toList()
                : Collections.emptyList();

        return new CompanyResponse(
                entity.getRuc(),
                entity.getRazonSocial(),
                entity.getEstado().name(),
                entity.getCondicion().name(),
                entity.getDireccion(),
                entity.getUbigeo(),
                entity.getDepartamento(),
                entity.getProvincia(),
                entity.getDistrito(),
                entity.getEsAgenteRetencion(),
                entity.getEsBuenContribuyente(),
                entity.getCreatedAt(),
                historial
        );
    }

}
