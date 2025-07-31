package com.Proyecto.Servicios;

import com.Proyecto.Futbol.Equipo;
import com.Proyecto.Futbol.Suplentes;
import com.Proyecto.Futbol.Titulares;

import java.io.FileWriter;
import java.io.IOException;

public class ExportadorCSV {
    public static void exportarJugadoresAEquipoCSV(Equipo equipo, String Futbol) {
        FileWriter writer = null;
        try {
            writer = new FileWriter(Futbol);
            writer.write("Es titular SI/NO, Nombre, Edad, Cantidad de goles\n");

            for (Titulares titulares : equipo.getTitulares()) {
                writer.write("SI," + titulares.getNombre() + "," + titulares.getEdad() + "," + titulares.getCantidadDeGoles() + "\n");
            }

            for (Suplentes suplentes : equipo.getSuplentes()) {
                writer.write("NO," + suplentes.getNombre() + "," + suplentes.getEdad() + "," + suplentes.getCantidadDeGoles() + "\n");
            }

            System.out.println("Jugadores Exportados correctamente a " + Futbol);
        } catch (IOException e) {
            System.out.println("Error al exportar CSV: " + e.getMessage());
        }
    }
}

