package com.Proyecto.Liga;

public class Clasificacion {
    private int puntaje;
    private int posicion;
    private String equipo;

    public Clasificacion(int puntaje, int posicion, String equipo) {
        this.puntaje = puntaje;
        this.posicion = posicion;
        this.equipo = equipo;
    }
    public int getPuntaje() { return puntaje; }
    public void setPuntaje(int puntaje) { this.puntaje = puntaje; }

    public int getPosicion() { return posicion; }
    public void setPosicion(int posicion) { this.posicion = posicion; }

    public String getEquipo() { return equipo; }
    public void setEquipo(String equipo) { this.equipo = equipo; }

    @Override
    public String toString() {
        return "Posición " + posicion + ": " + equipo + " - " + puntaje + " puntos";
    }
}

