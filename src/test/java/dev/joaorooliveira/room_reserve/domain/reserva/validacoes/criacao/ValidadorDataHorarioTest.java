package dev.joaorooliveira.room_reserve.domain.reserva.validacoes.criacao;

import dev.joaorooliveira.room_reserve.infra.exception.RegraNegocioException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidadorDataHorarioTest {

    private ValidadorDataHorario validadorDataHorario;

    @BeforeEach
    void prepararValidador() {
        validadorDataHorario = new ValidadorDataHorario();
    }

    @Test
    void deveImpedirQuandoDataForNoPassado() {

        LocalDate data = LocalDate.now().minusDays(1);

        assertThrows(RegraNegocioException.class, () ->
                validadorDataHorario.validar(
                        null,
                        data,
                        null,
                        null
                )
        );
    }

    @Test
    void deveImpedirQuandoDataForHojeEHoraInicioForNoPassado() {

        LocalDate data = LocalDate.now();
        LocalTime horaInicio = LocalTime.MIN;

        assertThrows(RegraNegocioException.class, () ->
                validadorDataHorario.validar(
                        null,
                        data,
                        horaInicio,
                        null
                )
        );
    }

    @Test
    void devePermitirQuandoDataForHojeEHoraInicioForFuturo() {

        LocalDate data = LocalDate.now();
        LocalTime horaInicio = LocalTime.MAX;

        assertDoesNotThrow(() ->
                validadorDataHorario.validar(
                        null,
                        data,
                        horaInicio,
                        null
                )
        );
    }

    @Test
    void devePermitirQuandoDataForNoFuturo() {

        LocalDate data = LocalDate.now().plusDays(1);
        LocalTime horaInicio = LocalTime.of(8, 0);

        assertDoesNotThrow(() ->
                validadorDataHorario.validar(
                        null,
                        data,
                        horaInicio,
                        null
                )
        );
    }
}