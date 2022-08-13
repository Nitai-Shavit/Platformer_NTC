package main;


import entities.Player;
import inputs.KeyboardInputs;
import inputs.MouseInputs;

import javax.swing.JPanel;
import java.awt.Graphics;

public class GamePanel extends JPanel {
    final int originalTileSize = 32; // 32x32 tile
    private MouseInputs mouseInputs;
    public Player player;

    public GamePanel() {
        mouseInputs = new MouseInputs();
        addKeyListener(new KeyboardInputs(this));
        addMouseListener(mouseInputs);
        addMouseMotionListener(mouseInputs);
        player = new Player(100, 100, 1);
    }


    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.fillRect(player.getX(), player.getY(), 32, 128);
    }
}
