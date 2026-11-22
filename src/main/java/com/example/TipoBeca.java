package com.example;

public enum TipoBeca {
    EXCELENCIA("Beca de Excelencia", "Exención total de tasas + dotación de 1.000 €"),
    RESIDENCIA("Beca de Residencia", "Exención total de tasas + ayuda de alojamiento"),
    FAMILIA_NUMEROSA("Beca de Familia Numerosa", "Exención total de tasas"),
    INCLUSION("Beca de Inclusión", "Exención total de tasas + dotación de apoyo tecnológico"),
    NINGUNA("Sin beca", "El estudiante no cumple ningún requisito");

    private final String nombre;
    private final String descripcion;

    TipoBeca(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
}