package com.demo.sunat.client;

import com.demo.sunat.dto.ProviderErrorResponse;
import com.demo.sunat.exception.RucInvalidoException;
import com.demo.sunat.exception.RucProviderException;
import feign.Response;
import feign.codec.ErrorDecoder;
import tools.jackson.databind.ObjectMapper;


import java.io.InputStream;
import java.nio.charset.StandardCharsets;


public class DecoletaErrorDecode implements ErrorDecoder {
    private final ObjectMapper objetMapper;
    private final ErrorDecoder defaultDecode = new Default();

    public DecoletaErrorDecode(ObjectMapper objetMapper) {
        this.objetMapper = objetMapper;
    }

    @Override
    public Exception decode(String s, Response response) {

        try {
            if (response.body() != null) {

                try (InputStream is = response.body().asInputStream()) {
                    byte[] bytes = is.readAllBytes();
                    String raw = new String(bytes, StandardCharsets.UTF_8);

                    ProviderErrorResponse error = objetMapper.readValue(raw,
                            ProviderErrorResponse.class);

                    if (response.status() == 422 && error.message() != null) {

                        if (error.message().toLowerCase().contains("ruc")) {
                            return new RucInvalidoException(error.message());
                        }
                        return new RucProviderException(error.message());
                    }

                    if (response.status() == 401) {
                        return new RucProviderException("Token invalido o expirado");
                    }
                    if (response.status() >= 500) {
                        return new RucProviderException("Proveedor de Ruc caido: " + error.message());
                    }

                    return new RucProviderException("ERROR PROVEEDOR: " + response.status() + " mensaje: " + error.message());
                }
            }
        }
            catch(Exception ignored)
            {

            }
        return defaultDecode.decode(s,response);
        //
    }
}