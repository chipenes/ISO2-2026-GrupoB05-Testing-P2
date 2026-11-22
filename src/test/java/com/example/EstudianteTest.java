package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class EstudianteTest {

    @Test
    void datosValidos_seGuardanCorrectamente() {
        Estudiante e = new Estudiante(7.5, 18000, 60, 40, 2);

        assertEquals(7.5, e.getNotaMedia(), 0.001);
        assertEquals(18000, e.getRentaFamiliar(), 0.001);
        assertEquals(60, e.getDistanciaKm(), 0.001);
        assertEquals(40, e.getDiscapacidad());
        assertEquals(2, e.getHermanos());
    }

    @Test
    void valoresLimiteValidos_noLanzanExcepcion() {
        assertDoesNotThrow(() -> new Estudiante(0, 0, 0, 0, 0));
        assertDoesNotThrow(() -> new Estudiante(10, 0, 0, 100, 0));
    }

    @Test
    void notaNegativa_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Estudiante(-0.1, 0, 0, 0, 0));
    }

    @Test
    void notaMayorQue10_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Estudiante(10.1, 0, 0, 0, 0));
    }

    @Test
    void rentaNegativa_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Estudiante(5, -1, 0, 0, 0));
    }

    @Test
    void distanciaNegativa_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Estudiante(5, 0, -1, 0, 0));
    }

    @Test
    void discapacidadNegativa_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Estudiante(5, 0, 0, -1, 0));
    }

    @Test
    void discapacidadMayorQue100_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Estudiante(5, 0, 0, 101, 0));
    }

    @Test
    void hermanosNegativos_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Estudiante(5, 0, 0, 0, -1));
    }
}