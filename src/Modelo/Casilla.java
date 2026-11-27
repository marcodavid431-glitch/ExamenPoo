/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.io.Serializable;

public class Casilla implements Serializable {
    private int fila;
    private int columna;
    private boolean esMina;
    private boolean estaDescubierta;
    private boolean estaMarcada;
    private int minasAdyacentes;

    public Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.esMina = false;
        this.estaDescubierta = false;
        this.estaMarcada = false;
        this.minasAdyacentes = 0;
    }

    public int getFila() { return fila; }
    public int getColumna() { return columna; }

    public boolean isEsMina() { return esMina; }
    public void setEsMina(boolean esMina) { this.esMina = esMina; }

    public boolean isEstaDescubierta() { return estaDescubierta; }
    public void setEstaDescubierta(boolean estaDescubierta) { this.estaDescubierta = estaDescubierta; }

    public boolean isEstaMarcada() { return estaMarcada; }
    public void setEstaMarcada(boolean estaMarcada) { this.estaMarcada = estaMarcada; }

    public int getMinasAdyacentes() { return minasAdyacentes; }
    public void setMinasAdyacentes(int minasAdyacentes) { this.minasAdyacentes = minasAdyacentes; }
}