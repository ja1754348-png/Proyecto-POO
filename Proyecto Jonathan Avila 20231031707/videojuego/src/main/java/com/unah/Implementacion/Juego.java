package com.unah.Implementacion;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;
import java.util.Random;

import com.unah.Juegos.Bala;
import com.unah.Juegos.Enemigo;
import com.unah.Juegos.Fondo;
import com.unah.Juegos.FinnWagner;
import com.unah.Juegos.Tile;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Juego extends Application {

    private Group root;
    private Scene escena;
    private Canvas lienzo;
    private GraphicsContext graficos;
    
    private FinnWagner finn; // <-- Usamos la clase FinnWagner
    private Fondo fondo;
    private ArrayList<Tile> tiles;
    private ArrayList<Enemigo> enemigos = new ArrayList<>();
    private ArrayList<Bala> balas = new ArrayList<>();
    

    public static boolean arriba, abajo, izquierda, derecha;
    public static HashMap<String, Image> imagenes = new HashMap<>();

    private int puntuacion = 0;
    private double tiempoEnemigo = 0;
    private boolean gameOver = false;
    private Random random = new Random();

    private int[][] tilemap = {
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0 },
        { 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 }
    };

    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage ventana) throws Exception {
        inicializarComponentes();
        gestionarEventos(ventana);
        cicloJuego();
    }

    public void inicializarComponentes() {
        root = new Group();
        escena = new Scene(root, 700, 500);
        lienzo = new Canvas(700, 500);
        root.getChildren().add(lienzo);
        graficos = lienzo.getGraphicsContext2D();

        cargarImagenes();

        // INICIALIZAMOS A FINN
        finn = new FinnWagner(320, 400, "finn.png", 5.5, 3);
        fondo = new Fondo(0, 0, "background", 0, "background");

        tiles = new ArrayList<>();
        for (int i = 0; i < tilemap.length; i++) {
            for (int j = 0; j < tilemap[i].length; j++) {
                if (tilemap[i][j] != 0) {
                    tiles.add(new Tile(tilemap[i][j], j * 70, i * 70, "tilemap", 2.5, 70, 70));
                }
            }
        }
    }

    public void cargarImagenes() {
        imagenes.put("tilemap", new Image("tilemap.png"));
        imagenes.put("finn.png", new Image("finn.png"));
        imagenes.put("bala.png", new Image("bala.png"));
        imagenes.put("omni.png", new Image("omni.png"));
        imagenes.put("shigaraki.png", new Image("shigaraki.png"));
        imagenes.put("gigantomachia.png", new Image("gigantomachia.png"));
        imagenes.put("background", new Image("background.png"));
    }

    public void gestionarEventos(Stage ventana) {
        ventana.setScene(escena);
        ventana.setTitle("F-1000: Operación Skynet");
        ventana.show();  

        escena.setOnKeyPressed(evento -> {
            switch (evento.getCode()) {
                case RIGHT: case D: derecha = true; break;
                case LEFT: case A: izquierda = true; break;
                case UP: case W: arriba = true; break;
                case DOWN: case S: abajo = true; break;
                case SPACE:
                    if (finn.puedeDisparar() && !gameOver) {
                        balas.add(new Bala(finn.getX() + 20, finn.getY()));
                    }
                    break;
                case R:
                    if (gameOver) reiniciarJuego();
                    break;
            }
        });

        escena.setOnKeyReleased(evento -> {
            switch (evento.getCode()) {
                case RIGHT: case D: derecha = false; break;
                case LEFT: case A: izquierda = false; break;
                case UP: case W: arriba = false; break;
                case DOWN: case S: abajo = false; break;
            }
        });
    }

    public void cicloJuego() {
        long tiempoInicial = System.nanoTime();
        AnimationTimer animationTimer = new AnimationTimer() {
            @Override
            public void handle(long tiempoActual) {
                double t = (tiempoActual - tiempoInicial) / 1000000000.0;
                if (!gameOver) actualizarEstado(t);
                pintar();
            }
        };
        animationTimer.start();
    }

    public void actualizarEstado(double t) {
        finn.mover();
        for (Tile tile : tiles) tile.mover();

        if (t - tiempoEnemigo > 1.5) {
            tiempoEnemigo = t;
            int tipo = random.nextInt(3) + 1;
            enemigos.add(new Enemigo(random.nextInt(600), -100, tipo));
        }

        for (int i = balas.size() - 1; i >= 0; i--) {
            Bala b = balas.get(i);
            b.mover();
            if (b.getY() < -50) balas.remove(i);
        }

        for (int i = enemigos.size() - 1; i >= 0; i--) {
            Enemigo e = enemigos.get(i);
            e.mover();
            if (e.getY() > 550) enemigos.remove(i);
        }

        // COLISIONES
        for (int i = balas.size() - 1; i >= 0; i--) {
            Bala b = balas.get(i);
            for (int j = enemigos.size() - 1; j >= 0; j--) {
                Enemigo e = enemigos.get(j);
                if (b.obtenerRectangulo().intersects(e.obtenerRectangulo().getBoundsInLocal())) {
                    balas.remove(i);
                    e.restarResistencia();
                    if (e.getResistencia() <= 0) { enemigos.remove(j); puntuacion += 100; }
                    break;
                }
            }
        }

        for (int i = enemigos.size() - 1; i >= 0; i--) {
            if (finn.obtenerRectangulo().intersects(enemigos.get(i).obtenerRectangulo().getBoundsInLocal())) {
                enemigos.remove(i);
                finn.setVidas(finn.getVidas() - 1);
                if (finn.getVidas() <= 0) terminarJuego();
            }
        }
    }

    public void pintar() {
    
        fondo.pintar(graficos);

        for (Tile tile : tiles) tile.pintar(graficos);
        for (Bala b : balas) b.pintar(graficos);
        for (Enemigo e : enemigos) e.pintar(graficos);
        if (!gameOver) finn.pintar(graficos);

        graficos.setFill(Color.WHITE);
        graficos.setFont(new Font("Arial", 20));
        graficos.fillText("Puntos: " + puntuacion, 20, 30);
        graficos.fillText("Vidas (Metal): " + finn.getVidas(), 20, 60);

        if (gameOver) {
            graficos.setFill(Color.RED);
            graficos.setFont(new Font("Arial", 50));
            graficos.fillText("GAME OVER", 220, 250);
            graficos.setFill(Color.WHITE);
            graficos.setFont(new Font("Arial", 20));
            graficos.fillText("Presiona 'R' para reiniciar", 240, 300);
        }
    }

    private void terminarJuego() {
        gameOver = true;
        
        Platform.runLater(() -> {
            TextInputDialog dialog = new TextInputDialog("Jugador");
            dialog.setTitle("Fin del Juego");
            dialog.setHeaderText("Has caído en combate, F-1000");
            dialog.setContentText("Ingresa tu nombre para guardar tu récord:");
            
            Optional<String> result = dialog.showAndWait();
            result.ifPresent(nombre -> {
                try (FileWriter fw = new FileWriter("puntuaciones.txt", true);
                     BufferedWriter bw = new BufferedWriter(fw);
                     PrintWriter out = new PrintWriter(bw)) {
                     
                    out.println(nombre + " - " + puntuacion + " pts");
                    
                } catch (Exception e) {
                    System.out.println("Error al guardar la puntuación: " + e.getMessage());
                }
            });
        });
    }

    private void reiniciarJuego() {
        finn = new FinnWagner(320, 400, "finn.png", 5.5, 3);
        enemigos.clear();
        balas.clear();
        puntuacion = 0;
        gameOver = false;
    }
}