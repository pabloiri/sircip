package com.cabreras.sircip.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class UtilsTest {

    @Test
    void zeroToNull_devuelveNull_cuandoEsNull() {
        assertThat(Utils.zeroToNull(null)).isNull();
    }

    @Test
    void zeroToNull_devuelveNull_cuandoEsBigDecimalZero() {
        assertThat(Utils.zeroToNull(BigDecimal.ZERO)).isNull();
    }

    @Test
    void zeroToNull_devuelveNull_cuandoEsCeroConEscalaCero() {
        assertThat(Utils.zeroToNull(new BigDecimal("0"))).isNull();
    }

    @Test
    void zeroToNull_devuelveNull_cuandoEsCeroConEscalaDistinta() {
        assertThat(Utils.zeroToNull(new BigDecimal("0.00"))).isNull();
        assertThat(Utils.zeroToNull(new BigDecimal("0.000000"))).isNull();
        assertThat(Utils.zeroToNull(new BigDecimal("-0.00"))).isNull();
    }

    @Test
    void zeroToNull_devuelveElMismoValor_cuandoEsPositivo() {
        BigDecimal valor = new BigDecimal("1234.56");
        assertThat(Utils.zeroToNull(valor)).isSameAs(valor);
    }

    @Test
    void zeroToNull_devuelveElMismoValor_cuandoEsNegativo() {
        BigDecimal valor = new BigDecimal("-10.50");
        assertThat(Utils.zeroToNull(valor)).isSameAs(valor);
    }

    @Test
    void zeroToNull_devuelveElMismoValor_cuandoEsMuyCercanoACero() {
        BigDecimal valor = new BigDecimal("0.0001");
        assertThat(Utils.zeroToNull(valor)).isEqualByComparingTo("0.0001");
    }
}