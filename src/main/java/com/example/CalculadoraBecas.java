package com.example;

public class CalculadoraBecas {

    public TipoBeca determinarBeca(Estudiante e) {

        // 1. Excelencia
        if (e.getNotaMedia() >= 8.5 && e.getRentaFamiliar() < 30000) {
            return TipoBeca.EXCELENCIA;
        }

        // 2. Residencia (nota 6,5 a menos de 8,5; ver suposición 1)
        if (e.getNotaMedia() >= 6.5 && e.getNotaMedia() < 8.5
                && e.getRentaFamiliar() < 20000
                && e.getDistanciaKm() > 50) {
            return TipoBeca.RESIDENCIA;
        }

        // 3. Familia numerosa
        if (e.getNotaMedia() >= 5.0 && e.getRentaFamiliar() < 15000
                && e.getHermanos() >= 3) {
            return TipoBeca.FAMILIA_NUMEROSA;
        }

        // 4. Inclusión
        if (e.getDiscapacidad() >= 33 && e.getNotaMedia() >= 5.0) {
            return TipoBeca.INCLUSION;
        }

        return TipoBeca.NINGUNA;
    }
}