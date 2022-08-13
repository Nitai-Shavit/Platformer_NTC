package main;

import entities.Entity;
import entities.Player;
import inputs.KeyboardInputs;

import java.util.ArrayList;


public class Game implements Runnable {
    private GameWindow gameWindow;
    private GamePanel gamePanel;
    private Thread gameThread;
    private ArrayList<Entity> entities;


    public static final int FPS_SET = 60; // Maximum FPS
    private final int UPDATE_TIME = 1000000000 / 20;// Minimum for how long does the game update [NanoSeconds]


    public Game() {
        gamePanel = new GamePanel();
        gameWindow = new GameWindow(gamePanel);
        gamePanel.requestFocus();
        startGameLoop();
        entities = new ArrayList<>();
    }

    private void startGameLoop() {
        gameThread = new Thread(this);
        gameThread.start();

    }

    private void updateGame() {
        for (Entity entity : entities) {
            entity.updatePosition();
        }
    }

    @Override
    public void run() {
        int frames = 0;
        long lastCheck = System.nanoTime();
        double timePerFrame = 1000000000.0 / FPS_SET;
        long lastFrame = System.nanoTime();
        long lastUpdate = System.nanoTime();
        long now = System.nanoTime();

        while (true) {
            now = System.nanoTime();

            // Game UPDATE
            if (now - lastUpdate >= UPDATE_TIME) {
                updateGame();
                lastUpdate = now;
            }
            //Render UPDATE
            if (now - lastFrame >= timePerFrame) {
                lastFrame = now;

                gamePanel.repaint();
                frames++;
            }
            //FPS CHECK
            if (System.nanoTime() - lastCheck >= 1000000000) {
                lastCheck = System.nanoTime();
                System.out.println("FPS: " + frames);
                frames = 0;
            }


        }
    }
}
