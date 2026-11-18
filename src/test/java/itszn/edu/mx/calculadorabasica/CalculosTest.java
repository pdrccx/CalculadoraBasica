package itszn.edu.mx.calculadorabasica;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculosTest {

    Calculos instancia = new Calculos();

    // ---- SUMA ----
    @Test
    public void pruebaSuma1() {
        int x = 4;
        int y = 2;
        int esperado = 6;
        int obtenido = instancia.suma(x, y);
        assertEquals(esperado, obtenido);
    }

    @Test
    public void pruebaSuma2() {
        int x = -5;
        int y = 3;
        int esperado = -2;
        int obtenido = instancia.suma(x, y);
        assertEquals(esperado, obtenido);
    }

    // ---- RESTA ----
    @Test
    public void pruebaResta1() {
        int x = 4;
        int y = 2;
        int esperado = 2;
        int obtenido = instancia.resta(x, y);
        assertEquals(esperado, obtenido);
    }

    @Test
    public void pruebaResta2() {
        int x = 6;
        int y = 8;
        int esperado = -2;
        int obtenido = instancia.resta(x, y);
        assertEquals(esperado, obtenido);
    }

    // ---- MULTIPLICACION ----
    @Test
    public void pruebaMultiplicacion1() {
        int x = 4;
        int y = 3;
        int esperado = 12;
        int obtenido = instancia.multiplicacion(x, y);
        assertEquals(esperado, obtenido);
    }

    @Test
    public void pruebaMultiplicacion2() {
        int x = 7;
        int y = 0;
        int esperado = 0;
        int obtenido = instancia.multiplicacion(x, y);
        assertEquals(esperado, obtenido);
    }

    // ---- DIVISION ----
    @Test
    public void pruebaDivision1() {
        int x = 10;
        int y = 2;
        double esperado = 5.0;
        double obtenido = instancia.division(x, y);
        assertEquals(esperado, obtenido, 0.0001);
    }

    @Test
    public void pruebaDivision2() {
        int x = 7;
        int y = 2;
        double esperado = 3.5;
        double obtenido = instancia.division(x, y);
        assertEquals(esperado, obtenido, 0.0001);
    }

    @Test
    public void pruebaDivisionEntreCero() {
        assertThrows(IllegalArgumentException.class, () -> instancia.division(5, 0));
    }
}