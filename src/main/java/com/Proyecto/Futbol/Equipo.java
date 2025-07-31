package com.Proyecto.Futbol;

import java.util.ArrayList;
import java.util.List;

public class Equipo {
    private String nombre;
    private List<Jugador> jugadores;
    private List<Titulares> titulares;
    private List<Suplentes> suplentes;

    // Constructor
    public Equipo(String nombre) {
        this.nombre = nombre;
        this.jugadores = new ArrayList<>();
        this.titulares = new ArrayList<>();
        this.suplentes = new ArrayList<>();
    }

    // Métodos de acceso (getters)
    public String getNombre() {
        return nombre;
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }

    public List<Titulares> getTitulares() {
        return titulares;
    }

    public List<Suplentes> getSuplentes() {
        return suplentes;
    }

    // Métodos para agregar jugadores
    public void agregarJugador(Jugador jugador) {
        jugadores.add(jugador);
    }

    public void eliminarJugador(Jugador jugador) {
        jugadores.remove(jugador);
    }

    public void agregarTitular(Titulares titular) {
        if (titulares.size() < 5) {
            titulares.add(titular);
        } else {
            System.out.println("No se pueden agregar más titulares, equipo completo.");
        }
    }

    public void agregarSuplente(Suplentes suplente) {
        if (suplentes.size() < 3) {
            suplentes.add(suplente);
        } else {
            System.out.println("No se pueden agregar más suplentes, equipo completo.");
        }
    }

    // Métodos para mostrar jugadores
    public void mostrarJugadores() {
        System.out.println("Jugadores del equipo " + nombre + ":");
        for (Jugador jugador : jugadores) {
            System.out.println(jugador.getDatos());
        }
    }

    public void mostrarTitulares() {
        System.out.println("Titulares del equipo " + nombre + ":");
        for (Titulares titular : titulares) {
            System.out.println(titular.getDatos());
        }
    }

    public void mostrarSuplentes() {
        System.out.println("Suplentes del equipo " + nombre + ":");
        for (Suplentes suplente : suplentes) {
            System.out.println(suplente.getDatos());
        }
    }
}
