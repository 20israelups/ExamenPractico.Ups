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
        calcularNumeros(); 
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

   
    private void calcularNumeros() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (!casillas[i][j].isTieneMina()) {
                    int minas = contarMinasAlrededor(i, j);
                    casillas[i][j].setMinasAlrededor(minas);
                }
            }
        }
    }

    private int contarMinasAlrededor(int fila, int col) {
        int minas = 0;
       
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int f = fila + i;
                int c = col + j;
                
                if (f >= 0 && f < FILAS && c >= 0 && c < COLUMNAS) {
                    if (casillas[f][c].isTieneMina()) {
                        minas++;
                    }
                }
            }
        }
        return minas;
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