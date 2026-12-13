package com.unah.Juegos;

import com.unah.Implementacion.Juego;
import javafx.scene.canvas.GraphicsContext;

public class FinnWagner extends Objetojuego {
    private int vidas;
    private long tiempoUltimoDisparo = 0;

    public FinnWagner(double x, double y, String nombreImagen, double velocidad, int vidas) {
        super(x, y, nombreImagen, velocidad);
        this.vidas = vidas;
        this.ancho = 60; // Tamaño de Finn en pantalla
        this.alto = 80;
    }

    public int getVidas() { return vidas; }
    public void setVidas(int vidas) { this.vidas = vidas; }

    @Override
    public void pintar(GraphicsContext graficos) {
        // Dibuja a Finn en su posición actual
        graficos.drawImage(Juego.imagenes.get(nombreImagen), x, y, ancho, alto);
        
        // Efecto visual de "Metal Líquido" cuando recibe daño (parpadeo)
        if (vidas == 2) {
            graficos.setGlobalAlpha(0.8);
        } else if (vidas == 1) {
            graficos.setGlobalAlpha(0.6);
        }
        graficos.setGlobalAlpha(1.0); // Restaurar transparencia
    }

    @Override
    public void mover() {
        // Movimiento en 8 direcciones (Arriba, Abajo, Izquierda, Derecha)
        // Limitado a los bordes de la ventana (700x500)
        if (Juego.derecha && x < 700 - ancho) x += velocidad;
        if (Juego.izquierda && x > 0) x -= velocidad;
        if (Juego.arriba && y > 0) y -= velocidad;
        if (Juego.abajo && y < 500 - alto) y += velocidad;
    }

    // Control de cadencia de disparo (Requisito del PDF)
    public boolean puedeDisparar() {
        long tiempoActual = System.currentTimeMillis();
        if (tiempoActual - tiempoUltimoDisparo > 250) { // Dispara cada 250ms
            tiempoUltimoDisparo = tiempoActual;
            return true;
        }
        return false;
    }

    public void sumarVida() {
        if (this.vidas < 5) { // Límite máximo de 5 vidas
            this.vidas++;
        }
    }
}