package main;

import entities.Entity;
import entities.Player;
import gamestates.Builder;
import gamestates.GameState;
import gamestates.Menu;
import gamestates.Playing;

import java.awt.*;
import java.util.ArrayList;

import static java.lang.Thread.sleep;


public class Game implements Runnable {

    private GameWindow gameWindow;
    private GamePanel gamePanel;
    private Thread gameThread;


    private Playing playing;
    private Menu menu;
    private Builder builder;

    public static final int TILES_DEFAULT_SIZE = 32;  // Default tile Size
    public static final float SCALE = 1.5f;  // SCALING FACTOR
    public static final int TILES_IN_WIDTH = 40;  // Columns of tiles
    public static final int TILES_IN_HEIGHT = 22;  // Rows of Tiles
    public static final int TILE_SIZE = (int) (TILES_DEFAULT_SIZE * SCALE);
    public static final int GAME_WIDTH = TILES_IN_WIDTH * TILE_SIZE;
    public static final int GAME_HEIGHT = TILES_IN_HEIGHT * TILE_SIZE;

    public static final int FPS_SET = 60;  // Maximum FPS
    private static final int TPS_SET = 60;    // Update ticks for second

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
        menu = new Menu(this);
        playing = new Playing(this);
        builder = new Builder(this);
    }

    private void startGameLoop() {
        gameThread = new Thread(this);
        gameThread.start();

    }

    private void updateGame() {
        switch (GameState.state) {
            case MENU:
                menu.update();
                break;
            case PLAYING:
                playing.update();
            case OPTIONS:
                break;
            case QUIT:
                System.exit(0);
                break;
            default:
                break;
        }
    }

    public void render(Graphics g) {
        switch (GameState.state) {
            case MENU:
                menu.draw(g);
                break;
            case PLAYING:
                playing.draw(g);
            default:
                break;
        }
    }

    public void windowFocusLost() {
        if (GameState.state == GameState.PLAYING) {
            playing.getPlayer().resetDirBooleans();
        }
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

            try {
                sleep((long) ((timePerUpdate - (System.nanoTime() - currentTime)) / 10000000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public Menu getMenu() {
        return menu;
    }

    public Playing getPlaying() {
        return playing;
    }

}
