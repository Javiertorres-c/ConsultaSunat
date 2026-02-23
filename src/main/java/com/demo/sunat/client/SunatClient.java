package com.demo.sunat.client;

import com.demo.sunat.dto.SunatRucResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "sunatClient", url = "${decoleta.base-url}", configuration = com.demo.sunat.config.FeignErrorConfig.class)
public interface SunatClient {

    @GetMapping("/v1/sunat/ruc")
    SunatRucResponse getRucInfo(@RequestParam("numero") String ruc,
                                @RequestHeader("Authorization") String authorization);
}
