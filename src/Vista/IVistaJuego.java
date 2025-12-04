package Vista;

import Modelo.Tablero;

public interface IVistaJuego {
    void mostrarTablero(Tablero tablero);
    void mostrarMensaje(String mensaje);
    void mostrarError(String error);
    String pedirCoordenada();
}
