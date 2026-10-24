package com.cabreras.sircip.service;

import java.math.BigDecimal;

public class Utils {

    public static BigDecimal zeroToNull(BigDecimal baseImponible) {
        return (baseImponible == null || baseImponible.compareTo(BigDecimal.ZERO) == 0) ? null : baseImponible;
    }
}