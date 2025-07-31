package com.Proyecto.Juego;

import com.Proyecto.Futbol.Equipo;
import com.Proyecto.Futbol.Jugador;

import java.util.*;

public class Partido {
    private Equipo equipoLocal;
    private Equipo equipoVisitante;
    private String resultado;
    private Map<Jugador, Integer> golesPorJugador;
    private List<Gol> goles;

    public Partido(Equipo equipoLocal, Equipo equipoVisitante) {
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.golesPorJugador = new HashMap<>();
        this.goles = new ArrayList<>();
    }

    public void registrarGol(Jugador jugador, int minuto) {
        goles.add(new Gol(jugador, this, minuto));
        golesPorJugador.put(jugador, golesPorJugador.getOrDefault(jugador, 0) + 1);
        jugador.agregarGol();
    }

    public Equipo getEquipoLocal() {
        return equipoLocal;
    }

    public Equipo getEquipoVisitante() {
        return equipoVisitante;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public Map<Jugador, Integer> getGolesPorJugador() {
        return Collections.unmodifiableMap(golesPorJugador);
    }

    public List<Gol> getGoles() {
        return Collections.unmodifiableList(goles);
    }

    @Override
    public String toString() {
        return equipoLocal.getNombre() + " vs " + equipoVisitante.getNombre();
    }
}
