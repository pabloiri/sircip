package com.cabreras.sircip.service;

import com.cabreras.sircip.dto.PercepcionResponse;
import com.cabreras.sircip.dto.PercepcionStrategyRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class PercepcionV2Service {

    private PercepcionService percepcionV1Service;
    private final List<PercepcionStrategy> strategyList;

    public List<PercepcionResponse> percepciones(LocalDate fecha, String cuit, Short jurisdiccion,
                                                 List<Short> jurisdicciones, BigDecimal baseImponible) {
        YearMonth periodo = YearMonth.from(fecha);
        baseImponible = Utils.zeroToNull(baseImponible);
        var request = new PercepcionStrategyRequest(periodo, cuit, jurisdiccion, jurisdicciones, baseImponible);
        var percepcionesSircip = percepcionV1Service.percepcion(fecha, cuit, jurisdiccion, baseImponible);
        var percepcionesNoSircip = strategyList.stream()
                .filter(strategy -> !strategy.adheridaSircip(periodo))
                .flatMap(strategy -> strategy.percepciones(request).stream())
                .toList();
        return Stream.concat(percepcionesSircip.stream(), percepcionesNoSircip.stream()).toList();
    }

}