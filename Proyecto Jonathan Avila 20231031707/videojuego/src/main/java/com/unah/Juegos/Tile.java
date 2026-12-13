package com.unah.Juegos;

import com.unah.Implementacion.Juego;
import javafx.scene.canvas.GraphicsContext;

public class Tile extends Objetojuego {
    private int xImagen;
    private int yImagen;
    private int tipoTile;

    public Tile(int tipoTile, double x, double y, String nombreImagen, double velocidad, int ancho, int alto) {
        super(x, y, nombreImagen, velocidad);
        this.tipoTile = tipoTile;
        this.ancho = 50; 
        this.alto = 50;

        switch (tipoTile) {
            case 1: // Nieve / Hielo 
                this.xImagen = 32; 
                this.yImagen = 256; 
                break;
            case 2: // Roca Gris Oscura
                this.xImagen = 128; 
                this.yImagen = 320; 
                break;
            case 3: // Nieve con textura
                this.xImagen = 64; 
                this.yImagen = 256; 
                break;
            default: 
                this.xImagen = 32; 
                this.yImagen = 256; 
                break;
        }
    }

    @Override
    public void pintar(GraphicsContext graficos) {
        graficos.drawImage(
            Juego.imagenes.get(nombreImagen),
            xImagen, yImagen, 32, 32, 
            x, y, ancho, alto        
        );
    }

    @Override
    public void mover() {
        if (Juego.arriba) {
            this.y += velocidad;
            if (this.y > 500) {
                this.y -= 500; 
            }
        }
    }
}