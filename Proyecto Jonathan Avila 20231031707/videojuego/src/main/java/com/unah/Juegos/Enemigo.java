package com.unah.Juegos;

import com.unah.Implementacion.Juego;
import javafx.scene.canvas.GraphicsContext;

public class Enemigo extends Objetojuego {

    private int resistencia;
    private int tipo;

    public Enemigo(double x, double y, int tipo) {
        super(x, y, "", 2.0); // Velocidad base
        this.tipo = tipo;
        this.ancho = 60;
        this.alto = 60;

        if (tipo == 1) { // Omni-Man (Rápido)
            this.nombreImagen = "omni.png";
            this.resistencia = 2;
            this.velocidad = 4.0;
        } else if (tipo == 2) { // Shigaraki (Zigzag)
            this.nombreImagen = "shigaraki.png";
            this.resistencia = 1;
            this.velocidad = 2.5;
        } else { // Gigantomachia (Lento y mucha vida)
             this.nombreImagen = "gigantomachia.png"; 
            this.resistencia = 4; 
            this.velocidad = 1.0; 
            this.ancho = 80; 
            this.alto = 80;
        }
    }

    public int getResistencia() { return resistencia; }
    public void restarResistencia() { this.resistencia--; }

    @Override
    public void pintar(GraphicsContext graficos) {
        graficos.drawImage(Juego.imagenes.get(nombreImagen), x, y, ancho, alto);
    }

    @Override
    public void mover() {
        y += velocidad; // Siempre bajan
        if (tipo == 2) {
            x += Math.sin(y / 30) * 3; // Movimiento zigzag para Shigaraki
        }
    }

}