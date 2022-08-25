package ui;

import gamestates.GameState;
import utilz.LoadSave;

import java.awt.*;
import java.awt.image.BufferedImage;

import static utilz.Constants.UI.MainMenu.Buttons.*;

public class MenuButton {

    private final int x;
    private final int y;
    private final int rowIndex;
    private int index;
    private final int xOffsetCenter = B_WIDTH / 2;
    private final GameState state;
    private BufferedImage[] images;
    private boolean mouseOver, mousePressed;
    private Rectangle bounds;

    public MenuButton(int x, int y, int rowIndex, GameState state) {
        this.x = x;
        this.y = y;
        this.rowIndex = rowIndex;
        this.state = state;
        loadImages();
        initBounds();
    }


    private void initBounds() {
        bounds = new Rectangle(x - xOffsetCenter, y, B_WIDTH, B_HEIGHT);
    }

    private void loadImages() {
        images = new BufferedImage[3];
        BufferedImage temp = LoadSave.getSpriteAtlas(LoadSave.USER_INTERFACE_DIR + "button_atlas.png");
        for (int i = 0; i < images.length; i++) {
            images[i] = temp.getSubimage(i * B_WIDTH_DEFAULT, rowIndex * B_HEIGHT_DEFAULT, B_WIDTH_DEFAULT, B_HEIGHT_DEFAULT);
        }
    }

    public void resetBools() {
        mouseOver = false;
        mousePressed = false;
    }

    public void applyGamestate() {
        GameState.state = state;
    }

    public void draw(Graphics g) {
        g.drawImage(images[index], x - xOffsetCenter, y, B_WIDTH, B_HEIGHT, null);

    }

    public void update() {
        index = 0;
        if (mouseOver)
            index = 1;
        if (mousePressed)
            index = 2;
    }

    public boolean isMouseOver() {
        return mouseOver;
    }

    public void setMouseOver(boolean mouseOver) {
        this.mouseOver = mouseOver;
    }

    public boolean isMousePressed() {
        return mousePressed;
    }

    public void setMousePressed(boolean mousePressed) {
        this.mousePressed = mousePressed;
    }

    public Rectangle getBounds() {
        return bounds;
    }

}
