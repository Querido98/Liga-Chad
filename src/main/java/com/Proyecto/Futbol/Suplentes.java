package com.Proyecto.Futbol;

public class Suplentes extends Jugador {
    private Equipo equipo;

    // Constructor
    public Suplentes(String nombre, int edad, int cantidadDeGoles, int minutosJugados, String posicion, Equipo equipo) {
        super(nombre, edad, cantidadDeGoles, minutosJugados, posicion);
        this.equipo = equipo;
    }

    // Getter y Setter
    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    // Lógica de rendimiento (menor peso que los titulares)
    @Override
    public double calculoDeRendimiento(double coeficiente) {
        return (getCantidadDeGoles() * coeficiente) + (getMinutosJugados() * 0.05);
    }

    // Representación textual
    @Override
    public String toString() {
        return "Suplente - " + super.toString();
    }
}