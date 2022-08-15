package main;

import entities.Entity;
import entities.Player;
import inputs.KeyboardInputs;
import inputs.MouseInputs;

import javax.swing.JPanel;
import java.awt.*;

import java.util.ArrayList;

import static main.Game.*;

public class GamePanel extends JPanel {
    private MouseInputs mouseInputs;
    private Game game;


    public GamePanel(Game game) {
        mouseInputs = new MouseInputs(this);
        addKeyListener(new KeyboardInputs(this));
        addMouseListener(mouseInputs);
        addMouseMotionListener(mouseInputs);
        this.game = game;
        setPanelSize();

    }


    private void setPanelSize() {
        Dimension size = new Dimension(GAME_WIDTH, GAME_HEIGHT);
        setPreferredSize(size);
    }


    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.black);
        for (int i = 0; i < TILES_IN_WIDTH * SCALE; i++)
            for (int j = 0; j < TILES_IN_HEIGHT * SCALE; j++)
                g.drawRect((int) (i * 32 * SCALE), (int) (j * 32 * SCALE), (int)(32 * SCALE), (int)(32 * SCALE));

        game.render(g);
    }


    public Game getGame() {
        return game;
    }
}
