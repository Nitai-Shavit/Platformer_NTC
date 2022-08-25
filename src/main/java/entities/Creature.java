package entities;

import static entities.EntityType.CREATURE;
import static utilz.Constants.PlayerConstants.*;
import static utilz.Methods.bool2int;

public class Creature extends Entity {

    protected boolean left, right, down, jump; // current direction action.
    float movementStrength; // how much momentum you put into horizontal movement.
    float jumpStrength; // How much momentum you put into Jumping
    boolean moving, attacking; // Current Action state.

    public Creature(int entityId,int x, int y, int mass, int width, int height, float entityScaling) {
        super(entityId,x, y, mass, width, height, entityScaling);
        currentAction = IDLE;
        entityType = CREATURE;
        animations = new Animation[7];
    }

    @Override
    void loadAnimations() {
        for (int i = 0; i < animations.length; i++) {
            if (i == ATTACK) {
                animations[i] = new Animation(0, i, 5, true);
            } else
                animations[i] = new Animation(0, i, 10, true);
        }
    }


    @Override
    public void update() {
        super.update();
        updateAnimationTick();
        setAnimation();
//        updateAnimationTick();
//        updateCurrentAction();
    }

    @Override
    public void updateMomentumX() {
        super.updateMomentumX();
        this.momentumX += ((bool2int(this.right)) - bool2int(this.left)) * this.movementStrength;
    }

    @Override
    public void updateMomentumY() {
        super.updateMomentumY();
        if (this.jump && !this.airborne) {
            this.momentumY += -this.jumpStrength;
        }
    }

    public void resetDirBooleans() {
        left = false;
        right = false;
        down = false;
        jump = false;
    }

    private void setAnimation() {
        int startAni = currentAction;
        currentAction = (moving) ? RUN : IDLE;
        if (airborne)
            currentAction = (dy < 0) ? JUMP : FALL;
        if (attacking) {
            currentAction = ATTACK;
        }
        if (startAni != currentAction)
            resetAnimation();
    }

    private void updateAnimationTick() {
        aniTick++;
        if (aniTick >= animations[currentAction].getAnimationTime()) {
            aniTick = 0;
            aniIndex++;
            if (aniIndex >= animations[currentAction].getSpriteLength()) {
                aniIndex = 0;
                attacking = false;
            }
        }
    }

    private void resetAnimation() {
        aniTick = 0;
        aniIndex = 0;
    }

    /**
     * Calculates and update anything related to the movement of the entity.
     */
    @Override
    public void updateSpeed() {
        super.updateSpeed();
        moving = dx != 0.0;
    }

    public void setLeft(boolean left) {
        this.left = left;
    }

    public void setJump(boolean jump) {
        this.jump = jump;
    }

    public void setRight(boolean right) {
        this.right = right;
    }

    public void setDown(boolean down) {
        this.down = down;
    }

    public boolean isLeft() {
        return left;
    }

    public boolean isJump() {
        return jump;
    }

    public boolean isRight() {
        return right;
    }

    public boolean isDown() {
        return down;
    }

    public float getMovementStrength() {
        return this.movementStrength;
    }

    public void setMoving(boolean moving) {
        this.moving = moving;
    }

    public void setAttacking(boolean attacking) {
        this.attacking = attacking;
    }

    public boolean isMoving() {
        return moving;
    }

    public boolean isAttacking() {
        return attacking;
    }

    public float getJumpStrength() {
        return this.jumpStrength;
    }

//    @Override
//    public void loadAnimations() {
//        for (int i = 0; i < 7; i++) {
//            animations[i].loadCreatureAnimations(0, i);
//        }
//    }
}
