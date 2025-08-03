package com.Proyecto.Servicios;

import com.Proyecto.modelo.Gol;
import com.Proyecto.modelo.Jugador;
import com.Proyecto.modelo.Partido;

import java.util.*;

public class RankingGoles {

    public Map<Jugador, Integer> generarRanking(List<Partido> partidos) {
        Map<Jugador, Integer> golesPorJugador = new HashMap<>();

        for (Partido partido : partidos) {
            for (Gol gol : partido.getGoles()) {
                Jugador jugador = gol.getJugador();
                golesPorJugador.put(jugador, golesPorJugador.getOrDefault(jugador, 0) + 1);
            }
        }

        return golesPorJugador;
    }

    public List<Map.Entry<Jugador, Integer>> obtenerTopGoleadores(List<Partido> partidos, int topN) {
        Map<Jugador, Integer> ranking = generarRanking(partidos);
        List<Map.Entry<Jugador, Integer>> lista = new ArrayList<>(ranking.entrySet());

        lista.sort((e1, e2) -> e2.getValue() - e1.getValue());

        return lista.subList(0, Math.min(topN, lista.size()));
    }

    public void mostrarRanking(List<Partido> partidos) {
        List<Map.Entry<Jugador, Integer>> ranking = obtenerTopGoleadores(partidos, Integer.MAX_VALUE);
        System.out.println("Ranking de Goleadores:");
        int pos = 1;
        for (Map.Entry<Jugador, Integer> entry : ranking) {
            System.out.printf("%d. %s - %d goles\n", pos++, entry.getKey().getNombre(), entry.getValue());
        }
    }
}