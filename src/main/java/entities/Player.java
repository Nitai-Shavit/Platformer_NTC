package entities;

import static main.Game.SCALE;
import static utilz.Constants.PlayerConstants.*;


public class Player extends Entity {

    // CONSTRUCTOR
    public Player(int x, int y, int mass, int width, int height, float entityScaling) {

        super(x, y, mass, width, height,entityScaling);
        xDrawOffset = (int) (entityScaling * 45 * SCALE);
        yDrawOffset = (int) (entityScaling * 42 * SCALE);
        this.spritePath = "player_sprites/";
        this.currentAction = IDLE;
        super.loadAnimations();
        this.movementStrength = 5;
        this.jumpStrength = 20 * mass;
        initHitbox(x + xDrawOffset, y + yDrawOffset, (int) (entityScaling * 18 * SCALE), (int) (entityScaling * 38 * SCALE));
    }

}



