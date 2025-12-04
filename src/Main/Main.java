package Main;

import Controlador.ControlJuego;
import Modelo.Tablero;
import Vista.ConsolaView;
import Vista.IVistaJuego;

public class Main {
    public static void main(String[] args) {
        Tablero modelo = new Tablero();
        IVistaJuego vista = new ConsolaView();
        ControlJuego controlador = new ControlJuego(modelo, vista);
        
        controlador.iniciarJuego();
    }
}