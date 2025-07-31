package com.Proyecto.Futbol;

public class Jugador {
    private String nombre;
    private Equipo equipo;
    private int edad;
    private int cantidadDeGoles;
    private int minutosJugados;
    private String posicion;

    public Jugador(String nombre, int edad, int cantidadDeGoles, int minutosJugados, String posicion) {
        this.nombre = nombre;
        this.edad = edad;
        this.cantidadDeGoles = cantidadDeGoles;
        this.minutosJugados = minutosJugados;
        this.posicion = posicion;
    }


    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getCantidadDeGoles() {
        return cantidadDeGoles;
    }

    public int getMinutosJugados() {
        return minutosJugados;
    }

    public String getPosicion() {
        return posicion;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void agregarGol() {
        cantidadDeGoles++;
    }

    public void agregarMinutos(int minutos) {
        minutosJugados += minutos;
    }

    public String getDatos() {
        return nombre + ", " + edad + ", " + posicion + ", " + cantidadDeGoles + " goles, " + minutosJugados
                + " minutos";
    }

    public double calculoDeRendimiento(double coeficiente) {
        return 0;
    }
}

