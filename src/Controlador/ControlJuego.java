package Controlador;

import Modelo.Tablero;
import Vista.IVistaJuego;
import Excepciones.CasillaYaDescubiertaException;

public class ControlJuego {
    private Tablero modelo;
    private IVistaJuego vista;
    private boolean juegoTerminado;

    public  ControlJuego(Tablero modelo, IVistaJuego vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.juegoTerminado = false;
    }

    public void iniciarJuego() {
        vista.mostrarMensaje("--- Buscaminas UPS ---");
        while (!juegoTerminado) {
            vista.mostrarTablero(modelo);
            try {
                procesarEntrada(vista.pedirCoordenada());
            } catch (Exception e) {
                vista.mostrarError(e.getMessage());
            }
        }
    }

    private void procesarEntrada(String entrada) throws Exception {
        if (entrada.length() < 2) throw new IllegalArgumentException("Formato inválido.");
        char filaChar = Character.toUpperCase(entrada.charAt(0));
        int fila = filaChar - 'A';
        int columna;
        try {
            columna = Integer.parseInt(entrada.substring(1)) - 1;
        } catch (NumberFormatException e) {
            throw new NumberFormatException("La columna debe ser un número.");
        }

        if (fila < 0 || fila >= 10 || columna < 0 || columna >= 10) {
            throw new IndexOutOfBoundsException("Coordenada fuera de rango.");
        }

        modelo.descubrirCasilla(fila, columna);
        
        if (modelo.getCasilla(fila, columna).isTieneMina()) {
            vista.mostrarMensaje("¡BOOM! Has perdido.");
            juegoTerminado = true;
            vista.mostrarTablero(modelo);
        }
    }
}