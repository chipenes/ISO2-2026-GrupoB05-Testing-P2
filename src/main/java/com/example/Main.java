package com.example;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        realizarOperaciones();
    }

    public static void realizarOperaciones() {
        try (Scanner sc = new Scanner(System.in)) {
            sc.useLocale(Locale.forLanguageTag("es-ES")); // permite escribir 8,5

            System.out.print("Nota media: ");
            double nota = sc.nextDouble();
            System.out.print("Renta familiar (€): ");
            double renta = sc.nextDouble();
            System.out.print("Distancia al campus (km): ");
            double distancia = sc.nextDouble();
            System.out.print("Grado de discapacidad (%): ");
            int discapacidad = sc.nextInt();
            System.out.print("Número de hermanos: ");
            int hermanos = sc.nextInt();

            Estudiante estudiante = new Estudiante(nota, renta, distancia, discapacidad, hermanos);
            TipoBeca beca = new CalculadoraBecas().determinarBeca(estudiante);

            System.out.println("Resultado: " + beca.getNombre());
            System.out.println("Incluye: " + beca.getDescripcion());
        } catch (IllegalArgumentException e) {
            System.out.println("Datos no válidos: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Debes introducir números.");
        }
    }
}