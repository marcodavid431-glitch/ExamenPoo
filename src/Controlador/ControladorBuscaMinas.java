/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.*;
import Vista.Vista;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class ControladorBuscaMinas {
    private Tablero tablero;
    private Vista vista;
    private ArchivoPartida archivo;

    public ControladorBuscaMinas(Tablero tablero, Vista vista) {
        this.tablero = tablero;
        this.vista = vista;
        this.archivo = new ArchivoPartida();
        conectarEventos();
        actualizarVistaCompleta();
    }

    private void conectarEventos() {
        for (int f = 0; f < Tablero.TAMANO; f++) {
            for (int c = 0; c < Tablero.TAMANO; c++) {
                final int fila = f;
                final int col = c;
                vista.getBoton(fila, col).addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        if (SwingUtilities.isLeftMouseButton(e)) {
                            manejarClicIzquierdo(fila, col);
                        } else if (SwingUtilities.isRightMouseButton(e)) {
                            manejarClicDerecho(fila, col);
                        }
                    }
                });
            }
        }
    }

    private void manejarClicIzquierdo(int fila, int col) {
        try {
            tablero.descubrirCasilla(fila, col);
            actualizarVistaCompleta();

            if (tablero.isJuegoTerminado()) {
                String msg = tablero.isVictoria()
                        ? "¡Felicidades! Has ganado el juego.\n¿Deseas jugar de nuevo?"
                        : " Pisaste una mina (X).\n¿Deseas reiniciar el tablero?";
                int opcion = JOptionPane.showConfirmDialog(vista, msg, "Fin del juego", JOptionPane.YES_NO_OPTION);
                if (opcion == JOptionPane.YES_OPTION) {
                    tablero.reiniciar();
                    actualizarVistaCompleta();
                }
            }
        } catch (CasillaYaDescubiertaException ex) {
            JOptionPane.showMessageDialog(vista, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void manejarClicDerecho(int fila, int col) {
        tablero.alternarMarca(fila, col);
        actualizarVistaCompleta();
    }
// Actualizamos 
    public void actualizarVistaCompleta() {
        for (int f = 0; f < Tablero.TAMANO; f++) {
            for (int c = 0; c < Tablero.TAMANO; c++) {
                Casilla casilla = tablero.getCasilla(f, c);

                if (casilla.isEstaDescubierta()) {
                    if (casilla.isEsMina()) {
                        vista.actualizarBoton(f, c, "X", false, Color.RED);
                    } else if (casilla.getMinasAdyacentes() > 0) {
                        vista.actualizarBoton(f, c, String.valueOf(casilla.getMinasAdyacentes()), false, Color.LIGHT_GRAY);
                    } else {
                        vista.actualizarBoton(f, c, "V", false, Color.WHITE);
                    }
                } else if (casilla.isEstaMarcada()) {
                    vista.actualizarBoton(f, c, "P", true, Color.ORANGE);
                } else {
                    vista.actualizarBoton(f, c, "", true, null);
                }
            }
        }
    }
}