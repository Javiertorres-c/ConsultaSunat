package com.demo.sunat.service;

import com.demo.sunat.client.SunatClient;
import com.demo.sunat.dto.CompanyResponse;
import com.demo.sunat.dto.ConsultaResponse;
import com.demo.sunat.dto.SunatRucResponse;
import com.demo.sunat.entity.Company;
import com.demo.sunat.entity.Consulta;
import com.demo.sunat.enums.ResultadoConsulta;
import com.demo.sunat.mapper.SunatMapper;
import com.demo.sunat.repository.CompanyRepository;
import com.demo.sunat.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class SunatService {

    private final SunatClient sunatClient;
    private final CompanyRepository companyRepo;
    private final ConsultaRepository consultaRepo;

    @Value("${decoleta.token}")
    private String token;

    public SunatService(SunatClient sunatClient, CompanyRepository companyRepo, ConsultaRepository consultaRepo) {
        this.sunatClient = sunatClient;
        this.companyRepo = companyRepo;
        this.consultaRepo = consultaRepo;
    }

    @Transactional(noRollbackFor = ResponseStatusException.class)
    public CompanyResponse consultarYRegistrar(String ruc) {
        Optional<Company> existingCompany = companyRepo.findByRuc(ruc);

        try {
            String auth = "Bearer " + token;
            SunatRucResponse dto = sunatClient.getRucInfo(ruc, auth);

            Company company = companyRepo.findByRuc(ruc)
                    .orElseGet(Company::new);

            SunatMapper.updateEntity(company,dto);

            Consulta log = new Consulta();
            log.setRucConsultado(ruc);
            log.setResultado(ResultadoConsulta.SUCCESS);
           log.setProviderStatusCode(200);
            log.setCompany(company);
            company.getConsultas().add(log);

            Company saved = companyRepo.save(company);


            return SunatMapper.toCompanyResponse(saved);

        } catch (ResponseStatusException e) {


            Consulta errorLog = new Consulta();
            errorLog.setRucConsultado(ruc);
            errorLog.setResultado(ResultadoConsulta.ERROR);
            errorLog.setProviderStatusCode(e.getStatusCode().value());
            errorLog.setMensajeError(e.getReason());
            consultaRepo.save(errorLog);
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public List<ConsultaResponse> obtenerHistorial(String ruc) {
        return consultaRepo.findByRucConsultadoOrderByCreatedAtDesc(ruc)
                .stream()
                .map(SunatMapper::toConsultaResponse)
                .toList();
    }

}
