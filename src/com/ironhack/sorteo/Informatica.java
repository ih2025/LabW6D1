package com.ironhack.sorteo;

public class Informatica implements SorteoClientes {
    private String nombre;
    private String telefono;

    @Override
    public void inscribirDatos(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        System.out.println("💻 Cliente inscrito en Informática: " + nombre + " (" + telefono + ")");
    }

    @Override
    public void comunicarResultado(int numeroGanador) {
        System.out.println("💻 Informática: Ha salido ganador el número " + numeroGanador);
    }
}
