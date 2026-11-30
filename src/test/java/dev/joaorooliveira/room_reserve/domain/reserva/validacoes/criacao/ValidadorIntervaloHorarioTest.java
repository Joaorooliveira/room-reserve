package dev.joaorooliveira.room_reserve.domain.reserva.validacoes.criacao;

import dev.joaorooliveira.room_reserve.infra.exception.RegraNegocioException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidadorIntervaloHorarioTest {

    private ValidadorIntervaloHorario validador;

    @BeforeEach
    void prepararValidador() {
        validador = new ValidadorIntervaloHorario();
    }

    @Test
    void devePermitirQuandoHoraInicioForAntesDaHoraFim() {
        LocalTime horaInicio = LocalTime.of(10, 0);
        LocalTime horaFim = LocalTime.of(11, 0);

        assertDoesNotThrow(() ->
                validador.validar(null, null, horaInicio, horaFim)
        );
    }

    @Test
    void deveImpedirQuandoHoraInicioForPosteriorAoFim() {
        LocalTime horaInicio = LocalTime.of(11, 0);
        LocalTime horaFim = LocalTime.of(10, 0);

        assertThrows(RegraNegocioException.class, () ->
                validador.validar(null, null, horaInicio, horaFim)
        );
    }

    @Test
    void deveImpedirQuandoHoraInicioForIgualAoFim() {
        LocalTime horaInicio = LocalTime.of(10, 0);
        LocalTime horaFim = LocalTime.of(10, 0);

        assertThrows(RegraNegocioException.class, () ->
                validador.validar(null, null, horaInicio, horaFim)
        );
    }
}