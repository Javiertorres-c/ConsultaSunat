package com.demo.sunat.enums;

public enum CondicionDomicilio {
    HABIDO, NO_HABIDO, PENDIENTE, DESCONOCIDO;

    public static CondicionDomicilio fromString(String val) {
        try {
            if (val == null) return DESCONOCIDO;
            return valueOf(val.toUpperCase().trim());
        } catch (Exception e) {
            return DESCONOCIDO;
        }
    }

}
