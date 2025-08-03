package com.Proyecto.modelo;

public class JugadorSuplente extends Jugador {
    private int minutosJugados;

    public JugadorSuplente(String nombre, int edad, String posicion, int minutosJugados) {
        super(nombre, edad, posicion);
        this.minutosJugados = minutosJugados;
    }

    public int getMinutosJugados() {
        return this.minutosJugados;
    }

    public void setMinutosJugados(int minutosJugados) {
        this.minutosJugados = minutosJugados;
    }

    @Override
    public double calculoDeRendimiento(double factor) {
        return getCantidadDeGoles() * factor + minutosJugados * 0.05;
    }
}
