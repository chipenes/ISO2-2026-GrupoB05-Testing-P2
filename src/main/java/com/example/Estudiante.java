package com.example;

public class Estudiante {

    private final double notaMedia;
    private final double rentaFamiliar;
    private final double distanciaKm;
    private final int discapacidad; // porcentaje 0-100
    private final int hermanos;

    public Estudiante(double notaMedia, double rentaFamiliar, double distanciaKm,
            int discapacidad, int hermanos) {
        if (notaMedia < 0 || notaMedia > 10)
            throw new IllegalArgumentException("La nota media debe estar entre 0 y 10");
        if (rentaFamiliar < 0)
            throw new IllegalArgumentException("La renta familiar no puede ser negativa");
        if (distanciaKm < 0)
            throw new IllegalArgumentException("La distancia no puede ser negativa");
        if (discapacidad < 0 || discapacidad > 100)
            throw new IllegalArgumentException("La discapacidad debe estar entre 0 y 100");
        if (hermanos < 0)
            throw new IllegalArgumentException("El número de hermanos no puede ser negativo");

        this.notaMedia = notaMedia;
        this.rentaFamiliar = rentaFamiliar;
        this.distanciaKm = distanciaKm;
        this.discapacidad = discapacidad;
        this.hermanos = hermanos;
    }

    public double getNotaMedia() {
        return notaMedia;
    }

    public double getRentaFamiliar() {
        return rentaFamiliar;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public int getDiscapacidad() {
        return discapacidad;
    }

    public int getHermanos() {
        return hermanos;
    }
}