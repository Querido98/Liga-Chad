package com.Proyecto.modelo;

import java.time.LocalTime;
import com.Proyecto.modelo.Equipo;

public class Gol {
    private Jugador jugador;
    private Equipo equipo;
    private int minuto;
    private LocalTime hora;

    public Gol(Jugador jugador, Equipo equipo, int minuto) {
        this.jugador = jugador;
        this.equipo = equipo;
        this.minuto = minuto;
        this.hora = LocalTime.now();
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public int getMinuto() {
        return minuto;
    }

    public LocalTime getHora() {
        return hora;
    }

    @Override
    public String toString() {
        return "Gol{" +
                "jugador=" + jugador.getNombre() +
                ", equipo=" + equipo.getNombre() +
                ", minuto=" + minuto +
                '}';
    }
}
