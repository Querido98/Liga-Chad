package com.Proyecto.Utils;

import com.Proyecto.Liga.Goleador;
import com.Proyecto.Liga.RankingGoles;

public class Imprimir {
    public static void mostrarMenu(){
            System.out.println("1. Mostrar jugadores de ambos equipos");
            System.out.println("2. Mostrar ranking de goleadores");
            System.out.println("3. Mostrar total de minutos jugados");
            System.out.println("4. Exportar jugadores de los equipos a CSV");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
        }

        public static void mensajeSalida() {
            System.out.println("Gracias por usar el sistema.");
        }

        public static void mensajeOpcionInvalida() {
            System.out.println("Opción inválida.");
        }

        public static void mostrarRankingGoleadores(RankingGoles ranking) {
            System.out.println("\n--- Ranking de Goleadores ---");
            for (Goleador g : ranking.obtenerRanking()) {
                System.out.println(g.getNombre() + " - " + g.getGoles() + " goles");
            }
        }

        public static void mostrarTotalMinutosJugados(RankingGoles ranking) {
            int total = ranking.totalMinutosJugados();
            System.out.println("\nTotal de minutos jugados por todos los goleadores: " + total + " minutos.");
        }

        @Override
        public String toString() {
            return "Imprimir []";
        }
    }

