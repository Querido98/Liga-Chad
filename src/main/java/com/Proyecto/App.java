package com.Proyecto;

import com.Proyecto.Futbol.Equipo;
import com.Proyecto.Futbol.Suplentes;
import com.Proyecto.Futbol.Titulares;
import com.Proyecto.Liga.RankingGoles;
import com.Proyecto.Servicios.ExportadorCSV;
import com.Proyecto.Utils.DatosDePrueba;
import com.Proyecto.Utils.Imprimir;

import java.util.Scanner;

public class App {
    private static final RankingGoles ranking = new RankingGoles();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Equipo equipoLocal = DatosDePrueba.crearEquipoManchester();
        Equipo equipoVisitante = DatosDePrueba.crearEquipoBarcelona();

        int opcion;
        do {
            Imprimir.mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    equipoLocal.mostrarTitulares();
                    equipoLocal.mostrarSuplentes();
                    equipoVisitante.mostrarTitulares();
                    equipoVisitante.mostrarSuplentes();
                    break;
                case 2:
                    Imprimir.mostrarRankingGoleadores(ranking);
                    break;
                case 3:
                    Imprimir.mostrarTotalMinutosJugados(ranking);
                    break;
                case 4:
                    ExportadorCSV.exportarJugadoresAEquipoCSV(equipoLocal, "equipoLocal.csv");
                    ExportadorCSV.exportarJugadoresAEquipoCSV(equipoVisitante, "equipoVisitante.csv");
                    System.out.println("Jugadores exportados correctamente.");
                    break;
                case 0:
                    Imprimir.mensajeSalida();
                    break;
                default:
                    Imprimir.mensajeOpcionInvalida();
            }

        } while (opcion != 0);

        scanner.close();
    }

    public static Titulares crearTitular(String nombre, int edad, int cantidadDeGoles, String posicion, Equipo equipo) {
        return new Titulares(nombre, edad, cantidadDeGoles, 0, posicion, equipo);
    }

    public static Suplentes crearSuplente(String nombre, int edad, int cantidadDeGoles, String posicion, Equipo equipo) {
        return new Suplentes(nombre, edad, cantidadDeGoles, 0, posicion, equipo);
    }

    public static void agregarGoleador(Titulares jugador, int cantidadGoles) {
        if (jugador.getEquipo() != null) {
            ranking.agregarGoleador(jugador, cantidadGoles);
        } else {
            System.out.println("El jugador no pertenece a ningún equipo.");
        }
    }
}