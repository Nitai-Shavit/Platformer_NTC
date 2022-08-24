package entities;

import static main.Game.SCALE;
import static utilz.Constants.PlayerConstants.IDLE;


public class Player extends Creature {

    // CONSTRUCTOR
    public Player(int x, int y, int mass, int width, int height, float entityScaling) {

        super(x, y, mass, width, height, entityScaling);
        xDrawOffset = (int) (entityScaling * 45 * SCALE);
        yDrawOffset = (int) (entityScaling * 42 * SCALE);
        this.currentAction = IDLE;
        super.loadAnimations();
        this.movementStrength = 5;
        this.jumpStrength = (float) (22.5 * mass);
        initHitbox(x + xDrawOffset, y + yDrawOffset, (int) (entityScaling * 18 * SCALE), (int) (entityScaling * 38 * SCALE));
    }

//    @Override
//    public void updatePosition() {
//        super.updatePosition();
//        if (Methods.inPortal((float) this.getHitBox().getX(), (float) this.getHitBox().getY(), (float) this.getHitBox().getWidth(), (float) this.getHitBox().getHeight(), this.getMapid())) {
//            Methods.transferMap(,MapManager.getMapbyId(this.getMapid()).getClosePortal((float) this.getHitBox().getX(), (float) this.getHitBox().getY()).getTransferMapId());
//        }
////        System.out.println(getMapid());
//    }
}



