package com.Proyecto.Futbol;

public class Transferencia {

    public void transferir(Jugador jugador, Equipo origen, Equipo destino) {
        if (!origen.getJugadores().contains(jugador)) {
            System.out.println("Error: El jugador " + jugador.getNombre() + " no pertenece al equipo "
                    + origen.getNombre() + ".");
            return;
        }

        origen.eliminarJugador(jugador);
        destino.agregarJugador(jugador);

        System.out.println("Transferencia realizada:");
        System.out.println("- Jugador: " + jugador.getNombre());
        System.out.println("- Desde: " + origen.getNombre());
        System.out.println("- Hacia: " + destino.getNombre());
    }
}