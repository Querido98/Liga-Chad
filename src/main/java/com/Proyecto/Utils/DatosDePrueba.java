package com.Proyecto.Utils;

import com.Proyecto.modelo.*;

import java.util.ArrayList;
import java.util.List;

public class DatosDePrueba {

    public static List<Equipo> generarEquiposDePrueba() {
        List<Equipo> equipos = new ArrayList<>();

        Equipo equipo1 = new Equipo("Los Halcones");
        Equipo equipo2 = new Equipo("Tigres Rojos");


        JugadorTitular t1 = new JugadorTitular("Carlos Pérez", 25, "Arquero", 400);
        JugadorTitular t2 = new JugadorTitular("Martín Gómez", 27, "Defensor", 350);
        JugadorTitular t3 = new JugadorTitular("Diego Torres", 24, "Mediocampista", 300);
        JugadorTitular t4 = new JugadorTitular("Alejandro Díaz", 26, "Delantero", 280);
        equipo1.agregarTitular(t1);
        equipo1.agregarTitular(t2);
        equipo1.agregarTitular(t3);
        equipo1.agregarTitular(t4);

        JugadorSuplente s1 = new JugadorSuplente("Luis Fernández", 22, "Delantero", 20);
        equipo1.agregarSuplente(s1);


        JugadorTitular t5 = new JugadorTitular("Juan Ramírez", 28, "Arquero", 420);
        JugadorTitular t6 = new JugadorTitular("Pablo Méndez", 26, "Defensor", 310);
        JugadorTitular t7 = new JugadorTitular("Matías López", 25, "Mediocampista", 295);
        JugadorTitular t8 = new JugadorTitular("Gonzalo Ríos", 23, "Delantero", 270);
        equipo2.agregarTitular(t5);
        equipo2.agregarTitular(t6);
        equipo2.agregarTitular(t7);
        equipo2.agregarTitular(t8);

        JugadorSuplente s2 = new JugadorSuplente("Emiliano Ruiz", 21, "Mediocampista", 50);
        equipo2.agregarSuplente(s2);

        equipos.add(equipo1);
        equipos.add(equipo2);

        return equipos;
    }
}