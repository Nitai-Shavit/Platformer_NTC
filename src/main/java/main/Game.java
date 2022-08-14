package main;

import entities.Entity;
import entities.Player;
import inputs.KeyboardInputs;
import levels.LevelManager;

import java.awt.*;
import java.util.ArrayList;


public class Game implements Runnable {

    private GameWindow gameWindow;
    private GamePanel gamePanel;
    private Thread gameThread;
    private LevelManager levelManager;

    public static final int TILES_DEFAULT_SIZE = 32;  // Default tile Size
    public static final float SCALE = 1.0f;  // SACLING FACTOR
    public static final int TILES_IN_WIDTH = 40;  // Columns of tiles
    public static final int TILES_IN_HEIGHT = 22;  // Rows of Tiles
    public static final int TILES_SIZE = (int) (TILES_DEFAULT_SIZE * SCALE);  // Rows of Tiles
    public static final int GAME_WIDTH = TILES_IN_WIDTH * TILES_SIZE;
    public static final int GAME_HEIGHT = TILES_IN_HEIGHT * TILES_SIZE;
//    public static final int GAME_WIDTH = 2560;
//    public static final int GAME_HEIGHT = 1440;


    public static final int FPS_SET = 60;  // Maximum FPS
    private final int TPS_SET = 60;    // Update ticks for second

    private ArrayList<Entity> entities;
    private Player player;

    public Game() {
        initClasses();
        gamePanel = new GamePanel(this);
        gameWindow = new GameWindow(gamePanel);
        gamePanel.requestFocus();
        System.out.println(gamePanel.getSize());
        entities = new ArrayList<>();
        entities.add(player);

        startGameLoop();
    }

    private void initClasses() {
        player = new Player(100, 100, 5, 3, 3);
        levelManager = new LevelManager(this);
    }

    private void startGameLoop() {
        gameThread = new Thread(this);
        gameThread.start();

    }

    private void updateGame() {
        for (Entity entity : entities) {
            entity.update();
        }
        levelManager.update();
    }

    public void render(Graphics g) {
        levelManager.draw(g);
        player.render(g);
    }

    public Player getPlayer() {
        return player;
    }

    public void windowFocusLost() {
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

            //Render UPDATE
            if (deltaFrame >= 1) {
                gamePanel.repaint();
                deltaFrame--;
                frames++;
            }
            //FPS & TPS CHECK
            if (System.nanoTime() - lastCheck >= 1000000000) {
                lastCheck = System.nanoTime();
                System.out.println("FPS: " + frames + "| TPS:" + ticks);
                ticks = 0;
                frames = 0;
            }


        }
    }


}
