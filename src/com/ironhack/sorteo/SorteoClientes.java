package com.ironhack.sorteo;

public interface SorteoClientes {
    void inscribirDatos(String nombre, String telefono);
    void comunicarResultado(int numeroGanador);
}
