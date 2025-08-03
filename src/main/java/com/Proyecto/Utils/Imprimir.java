package com.Proyecto.Utils;

import com.Proyecto.modelo.Equipo;
import com.Proyecto.modelo.JugadorSuplente;
import com.Proyecto.modelo.JugadorTitular;

import java.util.List;

public class Imprimir {

    public static void mostrarEquipos(List<Equipo> equipos) {
        for (Equipo equipo : equipos) {
            System.out.println("Equipo: " + equipo.getNombre());
            System.out.println("Titulares:");
            equipo.getTitulares().forEach(System.out::println);

            System.out.println("Suplentes:");
            equipo.getSuplentes().forEach(System.out::println);

            System.out.println("-------------------------");
        }
    }

    public static void mostrarPromedioGolesPorEquipo(List<Equipo> equipos) {
        for (Equipo equipo : equipos) {
            double promedio = equipo.calcularPromedioGoles();
            System.out.printf("Promedio de goles de %s: %.2f\n", equipo.getNombre(), promedio);
        }
    }

    public static void mostrarSuplentesNoIngresados(List<Equipo> equipos) {
        for (Equipo equipo : equipos) {
            List<JugadorSuplente> noIngresados = equipo.suplentesNoIngresados();
            if (!noIngresados.isEmpty()) {
                System.out.println("Suplentes NO ingresados en " + equipo.getNombre() + ":");
                noIngresados.forEach(System.out::println);
            }
        }
    }

    public static void mostrarTitularConMasMinutos(List<Equipo> equipos) {
        for (Equipo equipo : equipos) {
            JugadorTitular max = equipo.titularConMasMinutosJugados();
            if (max != null) {
                System.out.println("Titular con más minutos en " + equipo.getNombre() + ":");
                System.out.println(max);
            }
        }
    }
}
