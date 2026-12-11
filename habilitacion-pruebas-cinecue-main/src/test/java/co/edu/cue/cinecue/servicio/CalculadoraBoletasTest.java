// Habilitación individual: el uso de IA está prohibido por las reglas del curso.
package co.edu.cue.cinecue.servicio;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import co.edu.cue.cinecue.modelo.TipoSala;
import java.time.DayOfWeek;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalculadoraBoletasTest {

    private final CalculadoraBoletas calculadora = new CalculadoraBoletas();

    @ParameterizedTest(name = "{0}, {1} boletas, {2} años, {3}, preferencial {4}: {5}")
    @CsvSource({"Dos_D, 2, 30, THURSDAY, false, 24000",
            "VIP, 3, 70, TUESDAY, false, 45000",
            "Tres_D, 2, 11, FRIDAY, false, 22400",
            "Tres_D, 2, 60, FRIDAY, false, 19200",
            "DOS-D, 4, 30, WEDNESDAY, false, 38400",
            "VIP, 1, 8, SATURDAY, true, 21500",
            "VIP, 5, 30, SATURDAY, false, 100000",
            "VIP, 10, 30, SATURDAY, false, 200000",
            "VIP, 1, 11, WEDNESDAY, true, 18000",
            "DOS_D, 3, 30, FRIDAY, false, 36000"
    })
    void calculaElTotalDeLaCompra(TipoSala sala, int cantidad, int edad, DayOfWeek dia,
                                  boolean preferencial, long esperado) {
        assertThat(calculadora.calcularTotal(sala, cantidad, edad, dia, preferencial)).isEqualTo(esperado);
    }

    // cantidad de boletas que puede comprar debe estar entre 1 y 10
    @Test
    void rechazaCantidadDeBoletasMenorA1yMayorA10(){
        assertThatThrownBy(() -> calculadora.calcularTotal(TipoSala.VIP, 0, 30, DayOfWeek.MONDAY, false))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("La cantidad de boletas debe estar entre 1 y 10");
    }

    // edad debe estar entre 0 y 120
    @Test
    void rechazaEdadMenorA0yMayorA120(){
        assertThatThrownBy(() -> calculadora.calcularTotal(TipoSala.VIP, 1, -1, DayOfWeek.MONDAY, false))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("La edad debe estar entre 0 y 120");
        assertThatThrownBy(() -> calculadora.calcularTotal(TipoSala.VIP, 1, 121, DayOfWeek.MONDAY, false))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("La edad debe estar entre 0 y 120");
    }

  
 
}

