package com.example;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

public class MainTest {

    // Ejecuta el programa simulando que el usuario escribe "entrada"
    // y devuelve todo lo que el programa imprime.
    private String ejecutar(String entrada) {
        InputStream inOriginal = System.in;
        PrintStream outOriginal = System.out;
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(entrada.getBytes()));
            System.setOut(new PrintStream(salida));
            Main.realizarOperaciones();
        } finally {
            System.setIn(inOriginal);     // restaurar siempre
            System.setOut(outOriginal);
        }
        return salida.toString();
    }

    @Test
    void datosValidos_muestraLaBeca() {
        // nota, renta, distancia, discapacidad, hermanos (uno por línea)
        String resultado = ejecutar("9,0\n10000\n10\n0\n0\n");
        assertTrue(resultado.contains("Beca de Excelencia"));
    }

    @Test
    void notaFueraDeRango_muestraError() {
        String resultado = ejecutar("11\n10000\n10\n0\n0\n");
        assertTrue(resultado.contains("Datos no"));
    }

    @Test
    void textoEnVezDeNumero_muestraError() {
        String resultado = ejecutar("abc\n");
        assertTrue(resultado.contains("Debes introducir"));
    }

    @Test
    void main_seEjecutaSinFallar() {
        InputStream inOriginal = System.in;
        PrintStream outOriginal = System.out;
        try {
            System.setIn(new ByteArrayInputStream("3\n50000\n5\n0\n0\n".getBytes()));
            System.setOut(new PrintStream(new ByteArrayOutputStream()));
            assertDoesNotThrow(() -> Main.main(new String[0]));
        } finally {
            System.setIn(inOriginal);
            System.setOut(outOriginal);
        }
    }
}