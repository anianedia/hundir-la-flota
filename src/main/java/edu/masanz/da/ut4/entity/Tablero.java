package edu.masanz.da.ut4.entity;

import edu.masanz.da.ut4.util.Util;

public class Tablero {

//    anchura: Ancho del tablero.
//○ altura: Alto del tablero.
//○ nombreJugador: Nombre del jugador o dueño del tablero.
//○ barco1, barco2, barco3: Barcos colocados en el tablero

    private int altura;
    private int anchura;
    private String nombreJugador;
    private Barco barco1;
    private Barco barco2;
    private Barco barco3;

    public Tablero(int altura, int anchura, String nombreJugador) {
        this.altura = altura;
        this.anchura = anchura;
        this.nombreJugador = nombreJugador;
    }

    public boolean sePuedeColocarBarco(Barco barco) {
        if (barco.getFila() < 0) {return false; }
        if (barco.getFila() >= altura) {return false; }
        if (barco.getColumna() < 0) {return false; }
        if (barco.getColumna() >= anchura) {return false; }
        if (barco.isVertical()) {
//            if (barco.getFila() + barco.getLongitud()) {}
        }
        return true;
    }
}
