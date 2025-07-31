package com.Proyecto.Juego;

import com.Proyecto.Futbol.Jugador;

public class Gol {
    private Jugador jugador;
    private Partido partido;
    private int minuto;

    public Gol(Jugador jugador, Partido partido, int minuto) {
        this.jugador = jugador;
        this.partido = partido;
        this.minuto = minuto;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Partido getPartido() {
        return partido;
    }

    public int getMinuto() {
        return minuto;
    }

    @Override
    public String toString() {
        return "Gol de " + jugador.getNombre() + " al minuto " + minuto;
    }
}

