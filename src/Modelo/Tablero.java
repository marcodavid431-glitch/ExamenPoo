/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.io.Serializable;
import java.util.Random;

public class Tablero implements Serializable {
    public static final int TAMANO = 10;
    public static final int TOTAL_MINAS = 10;

    private Casilla[][] celdas;
    private boolean juegoTerminado;
    private boolean victoria;

    public Tablero() {
        reiniciar();
    }

    public void reiniciar() {
        celdas = new Casilla[TAMANO][TAMANO];
        juegoTerminado = false;
        victoria = false;

        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                celdas[i][j] = new Casilla(i, j);
            }
        }
        colocarMinas();
        calcularAdyacentes();
    }

    private void colocarMinas() {
        Random random = new Random();
        int minasColocadas = 0;
        while (minasColocadas < TOTAL_MINAS) {
            int f = random.nextInt(TAMANO);
            int c = random.nextInt(TAMANO);
            if (!celdas[f][c].isEsMina()) {
                celdas[f][c].setEsMina(true);
                minasColocadas++;
            }
        }
    }

    private void calcularAdyacentes() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                if (!celdas[i][j].isEsMina()) {
                    celdas[i][j].setMinasAdyacentes(contarMinasAlrededor(i, j));
                }
            }
        }
    }

    private int contarMinasAlrededor(int fila, int col) {
        int contador = 0;
        for (int i = fila - 1; i <= fila + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if (esCoordenadaValida(i, j) && celdas[i][j].isEsMina()) {
                    contador++;
                }
            }
        }
        return contador;
    }

    public boolean esCoordenadaValida(int fila, int col) {
        return fila >= 0 && fila < TAMANO && col >= 0 && col < TAMANO;
    }

    public void descubrirCasilla(int fila, int col) throws CasillaYaDescubiertaException {
        if (!esCoordenadaValida(fila, col)) {
            throw new ArrayIndexOutOfBoundsException("Coordenada fuera del tablero");
        }
        Casilla actual = celdas[fila][col];

        if (actual.isEstaDescubierta()) {
            throw new CasillaYaDescubiertaException("Esta casilla ya fue descubierta.");
        }
        if (actual.isEstaMarcada() || juegoTerminado) {
            return;
        }

        actual.setEstaDescubierta(true);

        // Si es mina -> Derrota
        if (actual.isEsMina()) {
            juegoTerminado = true;
            victoria = false;
            revelarTodasLasMinas();
            return;
        }

        // Si no tiene minas alrededor -> expandir vacías en cadena
        if (actual.getMinasAdyacentes() == 0) {
            for (int i = fila - 1; i <= fila + 1; i++) {
                for (int j = col - 1; j <= col + 1; j++) {
                    if (esCoordenadaValida(i, j) && !celdas[i][j].isEstaDescubierta()) {
                        try {
                            descubrirCasilla(i, j);
                        } catch (CasillaYaDescubiertaException ignored) {}
                    }
                }
            }
        }

        verificarVictoria();
    }

    public void alternarMarca(int fila, int col) {
        if (esCoordenadaValida(fila, col) && !celdas[fila][col].isEstaDescubierta() && !juegoTerminado) {
            celdas[fila][col].setEstaMarcada(!celdas[fila][col].isEstaMarcada());
        }
    }

    private void verificarVictoria() {
        int descubiertas = 0;
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                if (celdas[i][j].isEstaDescubierta() && !celdas[i][j].isEsMina()) {
                    descubiertas++;
                }
            }
        }
        if (descubiertas == (TAMANO * TAMANO) - TOTAL_MINAS) {
            juegoTerminado = true;
            victoria = true;
        }
    }

    private void revelarTodasLasMinas() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                if (celdas[i][j].isEsMina()) {
                    celdas[i][j].setEstaDescubierta(true);
                }
            }
        }
    }

    public Casilla getCasilla(int fila, int col) { return celdas[fila][col]; }
    public boolean isJuegoTerminado() { return juegoTerminado; }
    public boolean isVictoria() { return victoria; }
}