package com.Proyecto.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class Partido {
    private Equipo equipoLocal;
    private Equipo equipoVisitante;
    private List<Gol> goles;
    private String resultado;

    public Partido(Equipo equipoLocal, Equipo equipoVisitante) {
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.goles = new ArrayList<>();
        this.resultado = "0-0";
    }

    public Equipo getEquipoLocal() {
        return equipoLocal;
    }

    public Equipo getEquipoVisitante() {
        return equipoVisitante;
    }

    public List<Gol> getGoles() {
        return Collections.unmodifiableList(goles);
    }

    public void agregarGol(Gol gol) {
        if (!gol.getEquipo().equals(equipoLocal) && !gol.getEquipo().equals(equipoVisitante)) {
            throw new IllegalArgumentException("El equipo del gol no participa en este partido.");
        }
        goles.add(gol);
        actualizarResultado();
    }

    public int getGolesEquipo(Equipo equipo) {
        return (int) goles.stream().filter(g -> g.getEquipo().equals(equipo)).count();
    }

    private void actualizarResultado() {
        int golesLocal = 0;
        int golesVisitante = 0;

        for (Gol gol : goles) {
            if (gol.getEquipo().equals(equipoLocal)) {
                golesLocal++;
            } else if (gol.getEquipo().equals(equipoVisitante)) {
                golesVisitante++;
            }
        }
        resultado = golesLocal + "-" + golesVisitante;
    }

    @Override
    public String toString() {
        return "Partido{" +
                "equipoLocal=" + equipoLocal.getNombre() +
                ", equipoVisitante=" + equipoVisitante.getNombre() +
                ", resultado='" + resultado + '\'' +
                '}';
    }
}