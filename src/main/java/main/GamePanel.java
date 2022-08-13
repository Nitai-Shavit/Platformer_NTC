package main;


import entities.Entity;
import entities.Player;
import inputs.KeyboardInputs;
import inputs.MouseInputs;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;

import static utilz.Constants.PlayerConstants.*;

public class GamePanel extends JPanel {
    final int originalTileSize = 32; // 32x32 tile
    private MouseInputs mouseInputs;
    public Player player;
    private BufferedImage img;
    private BufferedImage[][] animations;
    private int aniTick, aniIndex, aniSpeed = 10;
    private int playerAction = IDLE;
    private ArrayList<Entity> entities;

    public GamePanel() {
        mouseInputs = new MouseInputs();
        loadAnimations();
        setPanelSize();
        addKeyListener(new KeyboardInputs(this));
        addMouseListener(mouseInputs);
        addMouseMotionListener(mouseInputs);
        player = new Player(100, 100, 1);
        entities = new ArrayList<>();
        entities.add(player);
    }

    private void loadAnimations() {
        animations = new BufferedImage[30][12];
        File[] files = new File("src/main/res/player_sprites").listFiles();
        int i = 0;
        assert files != null;
        for (File file : files) {
            if (file.isFile()) {
                importImg(file.getName());
                int animation_length = img.getWidth() / 120;
                for (int j = 0; j < animation_length; j++) {
                    animations[i][j] = img.getSubimage(120 * j, 0, 120, 80);
                }
                i++;
            }
        }
    }

    private void updateAnimationTick() {
        aniTick++;
        if (aniTick >= aniSpeed) {
            aniTick = 0;
            aniIndex++;
            if (aniIndex >= getSpriteAmount(playerAction))
                aniIndex = 0;
        }
    }

    private void importImg(String imgName) {
        InputStream is = getClass().getResourceAsStream("/player_sprites/" + imgName);
        try {
            img = ImageIO.read(is);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                is.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void setPanelSize() {
        Dimension size = new Dimension(1024, 768);
        setPreferredSize(size);
    }


    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        updateAnimationTick();
        g.drawImage(animations[playerAction][aniIndex], player.getX(), player.getY(), 240, 160, null);
    }
}
