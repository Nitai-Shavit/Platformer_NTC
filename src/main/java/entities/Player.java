package entities;

import static main.Game.SCALE;


public class Player extends Creature {

    // CONSTRUCTOR
    public Player(int x, int y, int mass, int width, int height, float entityScaling) {

        super(0, x, y, mass, width, height, entityScaling);
        xDrawOffset = (int) (entityScaling * 45 * SCALE);
        yDrawOffset = (int) (entityScaling * 42 * SCALE);
        init();
        initHitbox(x + xDrawOffset, y + yDrawOffset, (int) (entityScaling * 18 * SCALE), (int) (entityScaling * 38 * SCALE));
    }

    public void init() {
        super.loadAnimations();
        this.movementStrength = 5;
        this.jumpStrength = (float) (22.5 * mass);

    }

}



