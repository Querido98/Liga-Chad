package com.Proyecto.Utils;

import com.Proyecto.Futbol.Equipo;
import com.Proyecto.Futbol.Suplentes;
import com.Proyecto.Futbol.Titulares;

public class DatosDePrueba {

    public static Equipo crearEquipoBarcelona() {
        Equipo barcelona = new Equipo("Barcelona");

        barcelona.agregarTitular(new Titulares("Lionel Messi", 24, 20, 0, "Delantero", barcelona));
        barcelona.agregarTitular(new Titulares("Pedri", 20, 6, 0, "Centrocampista", barcelona));
        barcelona.agregarTitular(new Titulares("Frenkie de Jong", 23, 8, 0, "Centrocampista", barcelona));
        barcelona.agregarTitular(new Titulares("Araujo", 28, 2, 0, "Defensa", barcelona));
        barcelona.agregarTitular(new Titulares("Marc-André ter Stegen", 28, 0, 0, "Portero", barcelona));

        barcelona.agregarSuplente(new Suplentes("Ansu Fati", 21, 5, 0, "Delantero", barcelona));
        barcelona.agregarSuplente(new Suplentes("Sergi Roberto", 31, 1, 0, "Centrocampista", barcelona));

        return barcelona;
    }

    public static Equipo crearEquipoManchester() {
        Equipo manchester = new Equipo("Manchester");

        manchester.agregarTitular(new Titulares("Antony", 22, 7, 0, "Delantero", manchester));
        manchester.agregarTitular(new Titulares("Bruno Fernandes", 28, 10, 0, "Centrocampista", manchester));
        manchester.agregarTitular(new Titulares("Raphaël Varane", 30, 3, 0, "Defensa", manchester));
        manchester.agregarTitular(new Titulares("Casemiro", 31, 4, 0, "Centrocampista", manchester));
        manchester.agregarTitular(new Titulares("David de Gea", 32, 0, 0, "Portero", manchester));

        manchester.agregarSuplente(new Suplentes("Marcus Rashford", 25, 6, 0, "Delantero", manchester));
        manchester.agregarSuplente(new Suplentes("Jadon Sancho", 23, 2, 0, "Delantero", manchester));

        return manchester;
    }
}
