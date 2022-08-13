package main;

import entities.Entity;
import entities.Player;
import inputs.KeyboardInputs;

import java.awt.*;
import java.util.ArrayList;


public class Game implements Runnable {

    private GameWindow gameWindow;
    private GamePanel gamePanel;
    private Thread gameThread;


    public static final int FPS_SET = 120;  // Maximum FPS
    private final int TPS_SET = 60;    // Update ticks for second

    private ArrayList<Entity> entities;
    private Player player;

    public Game() {
        initClasses();
        gamePanel = new GamePanel(this);
        gameWindow = new GameWindow(gamePanel);
        gamePanel.requestFocus();

        entities = new ArrayList<>();
        entities.add(player);

        startGameLoop();
    }

    private void initClasses() {
        player = new Player(100, 100, 5);
    }

    private void startGameLoop() {
        gameThread = new Thread(this);
        gameThread.start();

    }

    private void updateGame() {
        for (Entity entity : entities) {
            entity.update();
        }
    }

    public void render(Graphics g) {
        player.render(g);
    }

    public Player getPlayer() {
        return player;
    }

    public void windowFocusLost(){
        player.resetDirBooleans();
    }

    @Override
    public void run() {
        //FPS|TPS Check
        int frames = 0;
        int ticks = 0;
        long lastCheck = 0;

        double timePerFrame = 1000000000.0 / FPS_SET;
        double timePerUpdate = 1000000000.0 / TPS_SET;

        long currentTime = System.nanoTime();
        long previousTime = currentTime;


        double deltaUpdate = 0.0;
        double deltaFrame = 0.0;


        while (true) {
            currentTime = System.nanoTime();

            // Game UPDATE
            deltaUpdate += (currentTime - previousTime) / timePerUpdate;
            deltaFrame += (currentTime - previousTime) / timePerFrame;
            previousTime = currentTime;
            if (deltaUpdate >= 1) {
                updateGame();
                deltaUpdate--;
                ticks++;
            }
            //TPS CHECK

            //Render UPDATE
            if (deltaFrame >= 1) {
                gamePanel.repaint();
                deltaFrame--;
                frames++;
            }
            //FPS CHECK
            if (System.nanoTime() - lastCheck >= 1000000000) {
                lastCheck = System.nanoTime();
                System.out.println("FPS: " + frames + "| TPS:" + ticks);
                ticks = 0;
                frames = 0;
            }



        }
    }


}
