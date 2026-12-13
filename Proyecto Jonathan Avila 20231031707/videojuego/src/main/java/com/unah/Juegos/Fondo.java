package com.unah.Juegos;

import com.unah.Implementacion.Juego;
import javafx.scene.canvas.GraphicsContext;

public class Fondo extends Objetojuego {
    private String nombreImagen2;
	private double x2;

	public Fondo(double x, double y, String nombreImagen, double velocidad, String nombreImagen2) {
		super(x, y, nombreImagen, velocidad);
		this.nombreImagen2 = nombreImagen2;
		this.ancho = (int) Juego.imagenes.get(nombreImagen).getWidth();
		this.alto = (int) Juego.imagenes.get(nombreImagen).getHeight();
		this.x2 = this.ancho;
	}

	@Override
	public void pintar(GraphicsContext graficos) {
		graficos.drawImage(Juego.imagenes.get(nombreImagen), x, y, 700, 500);
		graficos.drawImage(Juego.imagenes.get(nombreImagen2), x2, y, 700, 500);
	}

	@Override
	public void mover() {
		if (Juego.derecha) { x -= velocidad; x2 -= velocidad; }
		if (Juego.izquierda) { x += velocidad; x2 += velocidad; }
		if (x <= -700) x = 700;
		if (x2 <= -700) x2 = 700;
	}
}
