package org.iesalandalus.programacion.robot.modelo;

public enum Orientacion {
    NORTE ("Norte"),
    NOROESTE ("Noroeste"),
    ESTE ("Este"),
    SURESTE ("Sureste"),
    SUR ("Sur"),
    Suroeste ("Suroeste"),
    OESTE ("Oeste"),
    NOROES ("Noroeste");

    private final String nombre;

    private Orientacion (String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {


        return nombre;
    }
}
