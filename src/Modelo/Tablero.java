package Modelo;

import java.util.Random;
import Excepciones.CasillaYaDescubiertaException;

public class Tablero {
    private Casilla[][] casillas;
    private final int FILAS = 10;
    private final int COLUMNAS = 10;
    private final int MINAS = 10;

    public Tablero() {
        casillas = new Casilla[FILAS][COLUMNAS];
        inicializarTablero();
        colocarMinas();
    }

    private void inicializarTablero() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                casillas[i][j] = new Casilla();
            }
        }
    }

    private void colocarMinas() {
        Random rand = new Random();
        int minasColocadas = 0;
        while (minasColocadas < MINAS) {
            int f = rand.nextInt(FILAS);
            int c = rand.nextInt(COLUMNAS);
            if (!casillas[f][c].isTieneMina()) {
                casillas[f][c].setTieneMina(true);
                minasColocadas++;
            }
        }

    }

    public void descubrirCasilla(int fila, int col) throws CasillaYaDescubiertaException {
        if (casillas[fila][col].isDescubierta()) {
            throw new CasillaYaDescubiertaException("¡Esa casilla ya fue revelada!");
        }
        casillas[fila][col].setDescubierta(true);
    }

    public Casilla getCasilla(int f, int c) {
        return casillas[f][c];
    }
    
    public int getFilas() { return FILAS; }
    public int getColumnas() { return COLUMNAS; }
}