package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CalculadoraBecasTest {

    private final CalculadoraBecas calculadora = new CalculadoraBecas();

    // Atajo para no repetir "new Estudiante(...)" en cada test
    private TipoBeca beca(double nota, double renta, double dist, int disc, int hermanos) {
        return calculadora.determinarBeca(new Estudiante(nota, renta, dist, disc, hermanos));
    }

    // ---------- EXCELENCIA ----------
    @ParameterizedTest(name = "nota={0}, renta={1} -> {2}")
    @CsvSource({
        "8.5,  29999, EXCELENCIA",   // justo en los dos límites (cumple)
        "10,   0,     EXCELENCIA",   // valores máximos de nota
        "9.0,  29999, EXCELENCIA",
        "8.5,  30000, NINGUNA",      // renta justo en el límite (no cumple)
        "8.49, 29999, NINGUNA"       // nota justo por debajo (no cumple)
    })
    void excelencia(double nota, double renta, TipoBeca esperada) {
        // distancia 0, discapacidad 0, hermanos 0: nada más puede activarse
        assertEquals(esperada, beca(nota, renta, 0, 0, 0));
    }

    // ---------- RESIDENCIA ----------
    @ParameterizedTest(name = "nota={0}, renta={1}, dist={2} -> {3}")
    @CsvSource({
        "6.5,  19999, 51, RESIDENCIA",  // límite inferior de nota
        "8.49, 19999, 51, RESIDENCIA",  // límite superior de nota
        "7.0,  10000, 100, RESIDENCIA",
        "6.49, 19999, 51, NINGUNA",     // nota por debajo
        "7.0,  20000, 51, NINGUNA",     // renta en el límite (no cumple)
        "7.0,  19999, 50, NINGUNA"      // 50 km exactos no supera 50
    })
    void residencia(double nota, double renta, double dist, TipoBeca esperada) {
        assertEquals(esperada, beca(nota, renta, dist, 0, 0));
    }

    // ---------- FAMILIA NUMEROSA ----------
    @ParameterizedTest(name = "nota={0}, renta={1}, hermanos={2} -> {3}")
    @CsvSource({
        "5.0,  14999, 3, FAMILIA_NUMEROSA",  // todos los límites a la vez
        "6.0,  10000, 5, FAMILIA_NUMEROSA",
        "4.99, 14999, 3, NINGUNA",           // nota por debajo
        "5.0,  15000, 3, NINGUNA",           // renta en el límite
        "5.0,  14999, 2, NINGUNA"            // un hermano menos
    })
    void familiaNumerosa(double nota, double renta, int hermanos, TipoBeca esperada) {
        assertEquals(esperada, beca(nota, renta, 0, 0, hermanos));
    }

    // ---------- INCLUSIÓN ----------
    @ParameterizedTest(name = "nota={0}, discapacidad={1} -> {2}")
    @CsvSource({
        "5.0,  33,  INCLUSION",   // límites exactos
        "9.0,  100, INCLUSION" ,  // nota alta pero renta alta -> no excelencia
        "5.0,  32,  NINGUNA",     // discapacidad por debajo
        "4.99, 33,  NINGUNA"      // nota por debajo
    })
    void inclusion(double nota, int disc, TipoBeca esperada) {
        // renta 50000 para que no se active ninguna otra beca
        assertEquals(esperada, beca(nota, 50000, 0, disc, 0));
    }

    // ---------- PRIORIDADES (varias becas posibles) ----------
    @Test
    void excelencia_ganaAFamiliaNumerosa() {
        assertEquals(TipoBeca.EXCELENCIA, beca(9, 10000, 0, 0, 3));
    }

    @Test
    void residencia_ganaAFamiliaNumerosa() {
        assertEquals(TipoBeca.RESIDENCIA, beca(7, 10000, 60, 0, 3));
    }

    @Test
    void familiaNumerosa_ganaAInclusion() {
        assertEquals(TipoBeca.FAMILIA_NUMEROSA, beca(5, 10000, 0, 50, 3));
    }

    @Test
    void residencia_ganaAInclusion() {
        assertEquals(TipoBeca.RESIDENCIA, beca(7, 10000, 60, 50, 0));
    }

    // ---------- NINGUNA ----------
    @Test
    void sinRequisitos_devuelveNinguna() {
        assertEquals(TipoBeca.NINGUNA, beca(3, 50000, 5, 0, 0));
    }

    // ---------- TipoBeca ----------
    @Test
    void tipoBeca_devuelveNombreYDescripcion() {
        assertEquals("Beca de Excelencia", TipoBeca.EXCELENCIA.getNombre());
        assertTrue(TipoBeca.EXCELENCIA.getDescripcion().contains("1.000"));
    }
}