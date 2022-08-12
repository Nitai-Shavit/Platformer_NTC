package main;

import javax.swing.JFrame;

public class GameWindow {

    public GameWindow() {
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setSize(1920,1080);
        window.setVisible(true);

    }
}
