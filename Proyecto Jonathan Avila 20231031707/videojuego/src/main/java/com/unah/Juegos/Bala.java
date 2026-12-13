package com.unah.Juegos;

import com.unah.Implementacion.Juego;
import javafx.scene.canvas.GraphicsContext;

public class Bala extends Objetojuego {
    
    public Bala(double x, double y) {
        super(x, y, "bala.png", 10);
        this.ancho = 20;
        this.alto = 20;
    }

    @Override
    public void pintar(GraphicsContext graficos) {
        graficos.drawImage(Juego.imagenes.get(nombreImagen), x, y, ancho, alto);
    }

    @Override
    public void mover() {
        y -= velocidad; // Las balas suben
    }
}
