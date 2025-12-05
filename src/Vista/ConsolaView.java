package Vista;

import java.util.Scanner;
import Modelo.Tablero;
import Modelo.Casilla;

public class ConsolaView implements IVistaJuego {
    private Scanner scanner = new Scanner(System.in);

    @Override
    public void mostrarTablero(Tablero tablero) {
        System.out.println("\n   1 2 3 4 5 6 7 8 9 10"); 
        for (int i = 0; i < tablero.getFilas(); i++) {
            System.out.print((char)('A' + i) + "  "); 
            for (int j = 0; j < tablero.getColumnas(); j++) {
                Casilla c = tablero.getCasilla(i, j);
                if (c.isDescubierta()) {
                    if (c.isTieneMina()) {
                        System.out.print("X "); 
                    } else {
                        int minas = c.getMinasAlrededor();
                        
                        System.out.print((minas > 0 ? minas : "V") + " "); 
                    }
                } else {
                    System.out.print(". "); 
                }
            }
            System.out.println();
        }
        System.out.println(); 
    }

    @Override
    public String pedirCoordenada() {
        System.out.print("Ingrese coordenada a descubrir (ej. A5): ");
        return scanner.next();
    }

    @Override
    public void mostrarMensaje(String mensaje) { System.out.println(">>> " + mensaje); }
    @Override
    public void mostrarError(String error) { System.err.println("!!! " + error); }
}