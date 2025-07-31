package com.Proyecto.Liga;


import com.Proyecto.Futbol.Jugador;

public class Goleador {
    private Jugador jugador;
    private String equipo;
    private int cantidadGoles;

    public Goleador(Jugador jugador, String equipo, int cantidadGoles) {
        this.jugador = jugador;
        this.equipo = equipo;
        this.cantidadGoles = cantidadGoles;
    }

    // Getters y setters
    public Jugador getJugador() {
        return jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public int getCantidadGoles() {
        return cantidadGoles;
    }

    public void setCantidadGoles(int cantidadGoles) {
        this.cantidadGoles = cantidadGoles;
    }

    public String getNombre() {
        return jugador.getNombre();
    }

    @Override
    public String toString() {
        return jugador.getNombre() + " (" + equipo + "): " + cantidadGoles + " goles";
    }

    public String getGoles(){
        return null;
    }
}

