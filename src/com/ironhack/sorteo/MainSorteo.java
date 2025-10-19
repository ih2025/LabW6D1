package com.ironhack.sorteo;

import java.util.Random;

public class MainSorteo {
    public static void main(String[] args) {

        // Creamos las tiendas
        Papeleria papeleria = new Papeleria();
        Informatica informatica = new Informatica();

        // Inscribimos a los clientes
        papeleria.inscribirDatos("Laura López", "666111222");
        informatica.inscribirDatos("Carlos Pérez", "666333444");

        // Generamos un número ganador aleatorio del 1 al 1000
        Random random = new Random();
        int numeroGanador = random.nextInt(1000) + 1;

        // Comunicamos el resultado en ambas tiendas
        papeleria.comunicarResultado(numeroGanador);
        informatica.comunicarResultado(numeroGanador);
    }
}
