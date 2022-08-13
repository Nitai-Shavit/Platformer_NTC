package main;

import javax.swing.JFrame;

public class GameWindow {

    public GameWindow(GamePanel gamePanel) {
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setSize(1920,1080);
        window.setLocationRelativeTo(null);

        window.add(gamePanel);

        window.setVisible(true);

    }
}
