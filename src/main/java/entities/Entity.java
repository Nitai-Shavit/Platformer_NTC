package entities;

import main.Action;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import static utilz.Constants.Directions.*;
import static utilz.Constants.PlayerConstants.*;
import static utilz.Constants.WorldConstants.*;


public abstract class Entity {

    protected BufferedImage[][] animations;
    protected int aniTick, aniIndex, aniSpeed = 5;
    protected int currentAction;
    protected int x, y;
    float mass;
    float dx, d2x;
    float dy, d2y;
    float movementStrength;
    float jumpStrength;
    boolean moving, attacking;
    int direction = None;
    protected boolean left, up, right, down;


    List<Action> actions;

    public Entity(int x, int y, int mass) {
        this.x = x;
        this.y = y;
        this.mass = mass;
        dx = 0;
        dy = 0;
        d2x = 0;
        d2y = 0;
    }

    public void update() {
        updatePosition();
        updateAnimationTick();
        setAnimation();
    }


    public void updatePosition() {
        updateMovementValues();
        moving = dx != 0.0 || dy != 0.0;
        x += dx;
        y += dy;
    }

    public void updateMovementValues() {

    }

    // loads animations from res/player_sprites
    void loadAnimations() {
        animations = new BufferedImage[30][12];
        File[] files = new File("src/main/res/player_sprites").listFiles();
        int i = 0;
        assert files != null;
        for (File file : files) {
            if (file.isFile()) {
                InputStream is = getClass().getResourceAsStream("/player_sprites/" + file.getName());
                try {
                    assert is != null;
                    BufferedImage img = ImageIO.read(is);
                    int animation_length = img.getWidth() / 120; // Size of every Animation Frame is 120*80
                    for (int j = 0; j < animation_length; j++) {
                        animations[i][j] = img.getSubimage(120 * j, 0, 120, 80);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                } finally {
                    try {
                        assert is != null;
                        is.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    i++;
                }
            }
        }
    }

    public void render(Graphics g) {
        g.drawImage(animations[currentAction][aniIndex], (int) x, (int) y, 2 * 240, 2 * 160, null);
    }

    private void setAnimation() {
        int startAni = currentAction;
        currentAction = (moving) ? RUN : IDLE;
        if (attacking) {
            currentAction = ATTACK_1;
        }
        if (startAni != currentAction)
            resetAniTick();
    }

    private void updateAnimationTick() {
        aniTick++;
        if (aniTick >= aniSpeed) {
            aniTick = 0;
            aniIndex++;
            if (aniIndex >= getSpriteAmount(this.currentAction)) {
                aniIndex = 0;
                attacking = false;
            }
        }
    }

    private void resetAniTick() {
        aniTick = 0;
        aniIndex = 0;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void addX(int x) {
        this.x = x;
    }

    public void addY(int y) {
        this.y = y;
    }

    public void setDirection(int direction) {
        this.direction = direction;

    }

    public boolean isMoving() {
        return moving;
    }

    public void setMoving(boolean moving) {
        this.moving = moving;
    }

    public int getDirection() {
        return direction;
    }

    public void setAttacking(boolean attacking) {
        this.attacking = attacking;
    }

    public boolean isAttacking() {
        return attacking;
    }

    public void resetDirBooleans() {
        left = false;
        right = false;
        up = false;
        down = false;
    }

    public float getMovementStrength() {
        return this.movementStrength;
    }

    public float getJumpStrength() {
        return this.jumpStrength;
    }

    public float getMass() {
        return this.mass;
    }

    public int getCurrentAction() {
        return currentAction;
    }

    public boolean isLeft() {
        return left;
    }

    public boolean isUp() {
        return up;
    }

    public boolean isRight() {
        return right;
    }

    public boolean isDown() {
        return down;
    }

    public void setLeft(boolean left) {
        this.left = left;
    }

    public void setUp(boolean up) {
        this.up = up;
    }

    public void setRight(boolean right) {
        this.right = right;
    }

    public void setDown(boolean down) {
        this.down = down;
    }

    public float getdX() {
        return dx;
    }

    public float getdY() {
        return dy;
    }

    public void setdX(float dx) {

        if (Math.abs(dx) <= 0.001) dx = 0;
        else if (dx > MAX_SPEED) {
            dx = MAX_SPEED;
        } else if (dx < -MAX_SPEED) {
            dx = -MAX_SPEED;
        }
        this.dx = dx;
    }

    public void setCurrentAction(int currentAction) {
        this.currentAction = currentAction;
    }
}

