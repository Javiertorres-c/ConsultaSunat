package com.demo.sunat.enums;

public enum EstadoContribuyente {
    ACTIVO, BAJA, SUSPENDIDO, DESCONOCIDO;

    public static EstadoContribuyente fromString(String val) {
        try {
            if (val == null) return DESCONOCIDO;
            return valueOf(val.toUpperCase().trim());
        } catch (Exception e) {
            return DESCONOCIDO;
        }
    }
}
