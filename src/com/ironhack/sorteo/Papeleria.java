package com.ironhack.sorteo;

public class Papeleria implements SorteoClientes {
    private String nombre;
    private String telefono;

    @Override
    public void inscribirDatos(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        System.out.println("📚 Cliente inscrito en Papelería: " + nombre + " (" + telefono + ")");
    }

    @Override
    public void comunicarResultado(int numeroGanador) {
        System.out.println("📚 Papelería: Ha salido ganador el número " + numeroGanador);
    }
}
