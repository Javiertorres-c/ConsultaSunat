package com.demo.sunat.config;

import com.demo.sunat.dto.ProviderErrorResponse;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.http.HttpStatus;

import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class SunatErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {
        try (InputStream body = response.body().asInputStream()) {
            ObjectMapper mapper = new ObjectMapper();
            ProviderErrorResponse error = mapper.readValue(body, ProviderErrorResponse.class);
            return new ResponseStatusException(HttpStatus.valueOf(response.status()), error.message());
        } catch (Exception e) {
            return new ResponseStatusException(HttpStatus.valueOf(response.status()), "Error del proveedor");
        }
    }
}
