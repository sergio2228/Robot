package org.iesalandalus.programacion.robot.modelo;

public record Zona(int ancho, int alto) {

    public static final int ANCHO_MINIMO = 10;
    public static final int ANCHO_MAXIMO = 100;
    public static final int ALTO_MINIMO = 10;
    public static final int ALTO_MAXIMO = 100;

    // + Zona(ancho: int, alto: int) → comprueba que los datos son buenos
    public Zona {
        validarAncho(ancho);
        validarAlto(alto);
    }

    // + Zona() → la zona mínima (10 x 10)
    public Zona() {
        this(ANCHO_MINIMO, ALTO_MINIMO);
    }

    private void validarAncho(int ancho) {
        if (ancho < ANCHO_MINIMO || ancho > ANCHO_MAXIMO) {
            throw new IllegalArgumentException("Ancho no válido.");
        }
    }

    private void validarAlto(int alto) {
        if (alto < ALTO_MINIMO || alto > ALTO_MAXIMO) {
            throw new IllegalArgumentException("Alto no válido.");
        }
    }

    // el centro: la mitad del ancho y la mitad del alto
    public Coordenada getCentro() {
        return new Coordenada(ancho / 2, alto / 2);
    }

    // ¿la coordenada está dentro de la zona?
    public boolean pertenece(Coordenada coordenada) {
        Objects.requireNonNull(coordenada, "La coordenada no puede ser nula.");
        return perteneceX(coordenada.x()) && perteneceY(coordenada.y());
    }

    // la x va de 0 hasta ancho - 1
    private boolean perteneceX(int x) {
        return x >= 0 && x < ancho;
    }

    // la y va de 0 hasta alto - 1
    private boolean perteneceY(int y) {
        return y >= 0 && y < alto;
    }
}