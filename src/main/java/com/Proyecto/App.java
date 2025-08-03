package com.Proyecto;

import com.Proyecto.modelo.Equipo;
import com.Proyecto.Servicios.ExportadorCSV;
import com.Proyecto.Utils.DatosDePrueba;
import com.Proyecto.Utils.Imprimir;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        List<Equipo> equipos = DatosDePrueba.generarEquiposDePrueba();
        Scanner scanner = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\nBienvenido a Liga Chad ");
            System.out.println("1. Mostrar equipos y jugadores");
            System.out.println("2. Promedio de goles por equipo");
            System.out.println("3. Suplentes que no ingresaron");
            System.out.println("4. Titular con más minutos por equipo");
            System.out.println("5. Exportar jugadores a CSV");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            System.out.println();

            switch (opcion) {
                case 1 -> Imprimir.mostrarEquipos(equipos);
                case 2 -> Imprimir.mostrarPromedioGolesPorEquipo(equipos);
                case 3 -> Imprimir.mostrarSuplentesNoIngresados(equipos);
                case 4 -> Imprimir.mostrarTitularConMasMinutos(equipos);
                case 5 -> ExportadorCSV.exportarJugadoresPorEquipo(equipos, "src/main/resources/jugadores.csv");
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida. Intente nuevamente.");
            }

        } while (opcion != 0);

        scanner.close();
    }
}

