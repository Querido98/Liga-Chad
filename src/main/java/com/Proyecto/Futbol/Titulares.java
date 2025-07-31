package com.Proyecto.Futbol;

public class Titulares extends Jugador {
    private Equipo equipo;

    public Titulares(String nombre, int edad, int cantidadDeGoles, int minutosJugados, String posicion, Equipo equipo) {
        super(nombre, edad, cantidadDeGoles, minutosJugados, posicion);
        this.equipo = equipo;
    }


    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    @Override
    public double calculoDeRendimiento(double coeficiente) {
        return (getCantidadDeGoles() * coeficiente) + (getMinutosJugados() * 0.1);
    }

    @Override
    public String toString() {
        return "Titular - " + super.toString();
    }
}
