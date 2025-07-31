package com.Proyecto.Utils;

public class Salida {
    public static void mensajeDespedida() {
        System.out.println("\n═══════════════════════════════");
        System.out.println("¡Gracias por usar la Liga Chad!");
        System.out.println("Creado por Matías Olivera");
        System.out.println("Nos vemos en la próxima temporada");
        System.out.println("═══════════════════════════════\n");
    }

    public static void mensajeFinalizacionSistema() {
        System.out.println("El sistema se ha cerrado correctamente.");
    }

    public static void mensajeErrorFatal() {
        System.out.println("Error fatal: El sistema encontró un problema y debe cerrarse.");
    }

    public static void mostrarCreditos() {
        System.out.println("\n--- Créditos del sistema ---");
        System.out.println("Proyecto: Gestión de Liga Chad");
        System.out.println("Tecnología: Java 21 + VSCode");
        System.out.println("Desarrollador: Matías Olivera");
    }
}
