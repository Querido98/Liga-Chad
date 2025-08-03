package com.Proyecto.Servicios;

import com.Proyecto.modelo.Equipo;
import com.Proyecto.modelo.Jugador;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ExportadorCSV {

    public static void exportarJugadoresPorEquipo(List<Equipo> equipos, String rutaArchivo) {
        try (FileWriter writer = new FileWriter(rutaArchivo)) {
            writer.write("Equipo,Nombre,Edad,Posicion,Goles,Minutos Jugados\n");

            for (Equipo equipo : equipos) {
                for (Jugador jugador : equipo.getJugadores()) {
                    writer.write(String.format(
                            "%s,%s,%d,%S,%d\n",
                            equipo.getNombre(),
                            jugador.getNombre(),
                            jugador.getEdad(),
                            jugador.getPosicion(),
                            jugador.getCantidadDeGoles(),
                            jugador.getMinutosJugados()
                    ));
                }
            }

            System.out.println("Jugadores exportados correctamente a: " + rutaArchivo);

        } catch (IOException e) {
            System.out.println("Error al exportar jugadores a CSV: " + e.getMessage());
        }
    }
}
