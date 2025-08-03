package com.Proyecto.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Equipo {
    private String nombre;
    private List<Jugador> jugadores;
    private List<JugadorTitular> titulares;
    private List<JugadorSuplente> suplentes;

    public Equipo(String nombre) {
        this.nombre = nombre;
        this.jugadores = new ArrayList<>();
        this.titulares = new ArrayList<>();
        this.suplentes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public List<Jugador> getJugadores() {
        return Collections.unmodifiableList(jugadores);
    }

    public List<JugadorTitular> getTitulares() {
        return Collections.unmodifiableList(titulares);
    }

    public List<JugadorSuplente> getSuplentes() {
        return Collections.unmodifiableList(suplentes);
    }

    public void agregarTitular(JugadorTitular jugador) {
        if (!jugadores.contains(jugador)) {
            jugadores.add(jugador);
            titulares.add(jugador);
        }
    }

    public void agregarSuplente(JugadorSuplente jugador) {
        if (!jugadores.contains(jugador)) {
            jugadores.add(jugador);
            suplentes.add(jugador);
        }
    }

    public void transferirJugadores(Jugador jugador, Equipo destino) {
        if (jugadores.remove(jugador)) {
            if (jugador instanceof JugadorTitular) {
                titulares.remove(jugador);
                destino.agregarTitular((JugadorTitular) jugador);
            } else if (jugador instanceof JugadorSuplente) {
                suplentes.remove(jugador);
                destino.agregarSuplente((JugadorSuplente) jugador);
            } else {
                destino.agregarJugadorGeneral(jugador);
            }
        }
    }

    private void agregarJugadorGeneral(Jugador jugador) {
        if (!jugadores.contains(jugador)) {
            jugadores.add(jugador);
        }
    }

    public double calcularPromedioGoles() {
        if (jugadores.isEmpty()) return 0;
        int totalGoles = jugadores.stream().mapToInt(Jugador::getCantidadDeGoles).sum();
        return (double) totalGoles / jugadores.size();
    }

    public List<JugadorSuplente> suplentesNoIngresados() {
        List<JugadorSuplente> noIngresados = new ArrayList<>();
        for (JugadorSuplente sup : suplentes) {
            if (sup.getMinutosJugados() == 0) {
                noIngresados.add(sup);
            }
        }
        return noIngresados;
    }

    public JugadorTitular titularConMasMinutosJugados() {
        JugadorTitular max = null;
        for (JugadorTitular tit : titulares) {
            if (max == null || tit.getMinutosJugados() > max.getMinutosJugados()) {
                max = tit;
            }
        }
        return max;
    }
}