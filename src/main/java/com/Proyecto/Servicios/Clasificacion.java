package com.Proyecto.Servicios;

import com.Proyecto.modelo.Equipo;
import java.util.*;

public class Clasificacion {
    private Map<Equipo, Integer> puntosPorEquipo;
    private Map<Equipo, Integer> golesAFavor;
    private Map<Equipo, Integer> golesEnContra;

    public Clasificacion() {
        puntosPorEquipo = new HashMap<>();
        golesAFavor = new HashMap<>();
        golesEnContra = new HashMap<>();
    }

    public void agregarEquipo(Equipo equipo) {
        puntosPorEquipo.putIfAbsent(equipo, 0);
        golesAFavor.putIfAbsent(equipo, 0);
        golesEnContra.putIfAbsent(equipo, 0);
    }

    public void registrarPartido(Equipo equipoLocal, Equipo equipoVisitante, int golesLocal, int golesVisitante) {
        agregarEquipo(equipoLocal);
        agregarEquipo(equipoVisitante);

        golesAFavor.put(equipoLocal, golesAFavor.get(equipoLocal) + golesLocal);
        golesEnContra.put(equipoLocal, golesEnContra.get(equipoLocal) + golesVisitante);

        golesAFavor.put(equipoVisitante, golesAFavor.get(equipoVisitante) + golesVisitante);
        golesEnContra.put(equipoVisitante, golesEnContra.get(equipoVisitante) + golesLocal);

        if (golesLocal > golesVisitante) {
            puntosPorEquipo.put(equipoLocal, puntosPorEquipo.get(equipoLocal) + 3);
        } else if (golesLocal < golesVisitante) {
            puntosPorEquipo.put(equipoVisitante, puntosPorEquipo.get(equipoVisitante) + 3);
        } else {
            puntosPorEquipo.put(equipoLocal, puntosPorEquipo.get(equipoLocal) + 1);
            puntosPorEquipo.put(equipoVisitante, puntosPorEquipo.get(equipoVisitante) + 1);
        }
    }

    public List<Equipo> obtenerClasificacion() {
        List<Equipo> equipos = new ArrayList<>(puntosPorEquipo.keySet());
        equipos.sort((e1, e2) -> {
            int puntos1 = puntosPorEquipo.get(e1);
            int puntos2 = puntosPorEquipo.get(e2);
            if (puntos2 != puntos1) return puntos2 - puntos1;

            int diffGoles1 = golesAFavor.get(e1) - golesEnContra.get(e1);
            int diffGoles2 = golesAFavor.get(e2) - golesEnContra.get(e2);
            if (diffGoles2 != diffGoles1) return diffGoles2 - diffGoles1;

            return golesAFavor.get(e2) - golesAFavor.get(e1);
        });
        return equipos;
    }

    public int getPuntos(Equipo equipo) {
        return puntosPorEquipo.getOrDefault(equipo, 0);
    }

    public int getGolesAFavor(Equipo equipo) {
        return golesAFavor.getOrDefault(equipo, 0);
    }

    public int getGolesEnContra(Equipo equipo) {
        return golesEnContra.getOrDefault(equipo, 0);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Clasificación:\n");
        int posicion = 1;
        for (Equipo e : obtenerClasificacion()) {
            int puntos = puntosPorEquipo.get(e);
            int gf = golesAFavor.get(e);
            int gc = golesEnContra.get(e);
            int diff = gf - gc;
            sb.append(String.format("%d. %s - Pts: %d, GF: %d, GC: %d, Dif: %d\n",
                    posicion++, e.getNombre(), puntos, gf, gc, diff));
        }
        return sb.toString();
    }
}
