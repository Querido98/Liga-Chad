package com.Proyecto.modelo;

import com.Proyecto.Servicios.Clasificacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Liga {
    private String nombre;
    private List<Equipo> equipos;
    private List<Partido> partidos;
    private Clasificacion clasificacion;

    public Liga(String nombre) {
        this.nombre = nombre;
        this.equipos = new ArrayList<>();
        this.partidos = new ArrayList<>();
        this.clasificacion = new Clasificacion();
    }

    public String getNombre() {
        return nombre;
    }

    public List<Equipo> getEquipos() {
        return Collections.unmodifiableList(equipos);
    }

    public List<Partido> getPartidos() {
        return Collections.unmodifiableList(partidos);
    }

    public Clasificacion getClasificacion() {
        return clasificacion;
    }

    public void agregarEquipo(Equipo equipo) {
        if (!equipos.contains(equipo)) {
            equipos.add(equipo);
            clasificacion.agregarEquipo(equipo);
        }
    }

    public void agregarPartido(Partido partido) {
        partidos.add(partido);

        int golesLocal = 0;
        int golesVisitante = 0;
        for (Gol gol : partido.getGoles()) {
            if (gol.getEquipo().equals(partido.getEquipoLocal())) {
                golesLocal++;
            } else if (gol.getEquipo().equals(partido.getEquipoVisitante())) {
                golesVisitante++;
            }
        }
        clasificacion.registrarPartido(partido.getEquipoLocal(), partido.getEquipoVisitante(), golesLocal, golesVisitante);
    }

    @Override
    public String toString() {
        return "Liga{" +
                "nombre='" + nombre + '\'' +
                ", equipos=" + equipos.size() +
                ", partidos=" + partidos.size() +
                '}';
    }
}