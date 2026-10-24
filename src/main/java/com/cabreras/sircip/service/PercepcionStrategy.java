package com.cabreras.sircip.service;

import com.cabreras.sircip.dto.PercepcionResponse;
import com.cabreras.sircip.dto.PercepcionStrategyRequest;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.YearMonth;
import java.util.List;

public interface PercepcionStrategy {

    BigDecimal BD_100 = new BigDecimal("100.00");

    List<PercepcionResponse> percepciones(PercepcionStrategyRequest request);

    boolean adheridaSircip(YearMonth periodo);

    static @Nullable BigDecimal calcularImpuesto(@MonotonicNonNull BigDecimal baseImponible, BigDecimal alicuota) {
        return  (baseImponible == null || baseImponible.signum() == 0) ?
                null : baseImponible.multiply(alicuota).divide(BD_100, RoundingMode.HALF_UP);
    }

}
