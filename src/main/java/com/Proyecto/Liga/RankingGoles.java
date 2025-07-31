package com.Proyecto.Liga;

import com.Proyecto.Futbol.Jugador;
import com.Proyecto.Futbol.Titulares;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;



    public class RankingGoles {
        private List<Goleador> goleadores;

        public RankingGoles() {
            this.goleadores = new ArrayList<>();
        }

        public void agregarGoleador(Goleador goleador) {
            this.goleadores.add(goleador);
        }

        public void agregarGoleador(Jugador jugador, String equipo, int cantidadGoles) {
            this.goleadores.add(new Goleador(jugador, equipo, cantidadGoles));
        }

        public List<Goleador> generarRanking() {
            goleadores.sort(Comparator.comparingInt(Goleador::getCantidadGoles).reversed());
            return goleadores;
        }

        public void mostrarRanking() {
            generarRanking().forEach(g -> System.out.println(g));
        }

        public List<Goleador> obtenerRanking() {
            return generarRanking();
        }

        public int totalMinutosJugados() {
            return goleadores.stream()
                    .mapToInt(g -> g.getJugador().getMinutosJugados())
                    .sum();
        }

        @Override
        public String toString() {
            return "RankingGoles{" +
                    "goleadores=" + goleadores +
                    '}';
        }

        public void agregarGoleador(Titulares jugador, int cantidadGoles) {
        }
    }

