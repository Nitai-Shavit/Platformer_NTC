package gamestates;

import main.Game;
import ui.MenuButton;
import utilz.LoadSave;
import utilz.Methods;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

public class Menu extends State implements StateMethods {
    public static final int BUTTON_MARGIN = 150;
    public static final int BUTTON_DISTANCE = 70;
    private final int MENU_MARGIN = 45;
    private final MenuButton[] buttons = new MenuButton[4];
    private BufferedImage bgImage;
    private int menuX, menuY, menuWidth, menuHeight;
    private GameState[] gameStatesMenuOrder = {GameState.PLAYING, GameState.OPTIONS, GameState.QUIT, GameState.BUILDER};
    private final MenuButton[] buttons = new MenuButton[gameStatesMenuOrder.length - Methods.bool2int(!Game.DEV)];

    public Menu(Game game) {
        super(game);
        loadBackground();
        loadButtons();
    }

    /**
     * Loads the menu_background.png (not the menu screen background)
     */
    private void loadBackground() {
        bgImage = LoadSave.getSpriteAtlas(LoadSave.USER_INTERFACE_DIR, "menu_background.png");
        menuWidth = (int) (bgImage.getWidth() * Game.SCALE);
        menuHeight = (int) (bgImage.getHeight() * Game.SCALE);
        menuX = Game.GAME_WIDTH / 2 - menuWidth / 2;
        menuY = (int) (MENU_MARGIN * Game.SCALE);
    }

    /**
     * Creates all buttons and loads them.
     */
    private void loadButtons() {
        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = new MenuButton(Game.GAME_WIDTH / 2, (int) ((BUTTON_MARGIN + BUTTON_DISTANCE * i) * Game.SCALE), GameState.getMenuTextureContextIndex(gameStatesMenuOrder[i]), gameStatesMenuOrder[i]);
        }
    }


    /**
     * Reset All buttons in menu.
     */
    private void resetButtons() {
        for (MenuButton mb : buttons) {
            mb.resetBools();
        }
    }

    @Override
    public void update() {
        for (MenuButton mb : buttons) {
            mb.update();
        }
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(bgImage, menuX, menuY, menuWidth, menuHeight, null);
        for (MenuButton mb : buttons) {
            mb.draw(g);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        for (MenuButton mb : buttons) {
            if (isIn(e, mb))
                mb.setMousePressed(true);
        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        for (MenuButton mb : buttons) {
            if (isIn(e, mb)) {
                if (mb.isMousePressed())
                    mb.applyGamestate();
                break;
            }
        }
        resetButtons();
    }


    @Override
    public void mouseMoved(MouseEvent e) {
        for (MenuButton mb : buttons) {
            mb.setMouseOver(false);
            if (isIn(e, mb)) {
                mb.setMouseOver(true);
                break;
            }
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            GameState.state = GameState.PLAYING;
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
