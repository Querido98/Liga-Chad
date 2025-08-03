package com.Proyecto.modelo;

public abstract class Jugador {
    private String nombre;
    private int edad;
    private int cantidadDeGoles;
    private String posicion;

    public Jugador(String nombre, int edad, String posicion) {
        this.nombre = nombre;
        this.edad = edad;
        this.posicion = posicion;
        this.cantidadDeGoles = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getCantidadDeGoles() {
        return cantidadDeGoles;
    }

    public void incrementarGoles() {
        this.cantidadDeGoles++;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    @Override
    public String toString() {
        return nombre + " (" + posicion + ", edad: " + edad + ", goles: " + cantidadDeGoles + ")";
    }

    public abstract double calculoDeRendimiento(double factor);

    public abstract int getMinutosJugados();
    }


