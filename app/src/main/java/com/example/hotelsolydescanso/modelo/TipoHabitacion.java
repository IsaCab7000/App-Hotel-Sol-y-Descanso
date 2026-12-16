package com.example.hotelsolydescanso.modelo;

import java.math.BigDecimal;

public enum TipoHabitacion {

    INDIVIDUAL(new BigDecimal("20.00")),
    DOBLE(new BigDecimal("35.00")),
    FAMILIAR(new BigDecimal("80.00"));

    private BigDecimal tarifaBase;

    TipoHabitacion(BigDecimal tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public BigDecimal getTarifaBase() {
        return tarifaBase;
    }
}
