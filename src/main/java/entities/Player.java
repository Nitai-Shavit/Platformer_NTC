package entities;

import main.Action;
import utilz.Movement;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import static utilz.Constants.PlayerConstants.*;
import static utilz.Constants.WorldConstants.MAX_SPEED;


public class Player extends Entity {
    private int playerAction = IDLE;
    private BufferedImage[][] animations;
    private int aniTick, aniIndex, aniSpeed = 5;
    private Movement movement;


    // CONSTRUCTOR
    public Player(int x, int y, int mass) {
        super(x, y, mass);
        loadAnimations();
        this.movement = new Movement(this);
        this.movementStrength = 5;
        this.jumpStrength = 2;
    }

    // loads animations from res/player_sprites
    private void loadAnimations() {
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
                    int animation_length = img.getWidth() / 120;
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

    public void updateMovementValues() {
        movement.updateXSpeed();
    }
//    @Override
//    private void updateMomentum() {
//        super.updateMomentum();
////        moving = false;
////        if (!left && !right && !up && !down) {
////            return;
////        }
////        moving = true;
////        if (left && !right) {
////            dx += Movement.class().calculateXSpeed()
////        } else if (right && !left) {
////            dx += (movementStrength / mass + (mass * d2x) / mass) / MAX_SPEED;
////        }
////
////        if (up && !down) {
////            dy -= jumpStrength / mass;
////        } else if (down && !up) {
////            dy += jumpStrength / mass;
////        }
//
//        dx = movement.calculateXSpeed();
//    }

    @Override
    public void update() {
        super.update();
        updateAnimationTick();
        setAnimation();
    }


    public void render(Graphics g) {
        g.drawImage(animations[playerAction][aniIndex], (int) x, (int) y, 2 * 240, 2 * 160, null);
    }

    private void setAnimation() {
        int startAni = playerAction;
        playerAction = (moving) ? RUN : IDLE;
        if (attacking) {
            playerAction = ATTACK_1;
        }
        if (startAni != playerAction)
            resetAniTick();
    }

    private void resetAniTick() {
        aniTick = 0;
        aniIndex = 0;
    }

    private void updateAnimationTick() {
        aniTick++;
        if (aniTick >= aniSpeed) {
            aniTick = 0;
            aniIndex++;
            if (aniIndex >= getSpriteAmount(getPlayerAction()))
                aniIndex = 0;
            attacking = false;
        }
    }


    //Getters


    public int getPlayerAction() {
        return playerAction;
    }


    //Setters
    public void setPlayerAction(int playerAction) {
        this.playerAction = playerAction;
    }
}



