package com.unah.Juegos;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public abstract class Objetojuego {
    
    protected double x;
    protected double y;
    protected String nombreImagen;
    protected double velocidad;
    protected int ancho;
    protected int alto;

    public Objetojuego(double x, double y, String nombreImagen, double velocidad) {
        this.x = x;
        this.y = y;
        this.nombreImagen = nombreImagen;
        this.velocidad = velocidad;
    }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }

    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    public String getNombreImagen() { return nombreImagen; }
    public void setNombreImagen(String nombreImagen) { this.nombreImagen = nombreImagen; }

    public double getVelocidad() { return velocidad; }
    public void setVelocidad(double velocidad) { this.velocidad = velocidad; }

    public int getAncho() { return ancho; }
    public void setAncho(int ancho) { this.ancho = ancho; }

    public int getAlto() { return alto; }
    public void setAlto(int alto) { this.alto = alto; }

    public abstract void pintar(GraphicsContext graficos);
    public abstract void mover();

    // Método vital para la gestión de colisiones (Requisito PDF)
    public Rectangle obtenerRectangulo() {
        return new Rectangle(x, y, ancho, alto);
    }
}