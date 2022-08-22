package main;

import entities.Entity;

import static utilz.Constants.WorldConstants.*;
import static utilz.Methods.*;

public class Movement {

    public static void updateXPosition(Entity entity) {
        entity.getHitBox().x += entity.getDx();
    }

    public static void updateXSpeed(Entity entity) {
        entity.setDx(entity.getDx() + (entity.getMomentumX() + entity.getForceX()) / entity.getMass());
        if (Math.abs(entity.getDx()) <= 0.001f) entity.setDx(0);
        else if (entity.getDx() > MAX_HORIZONTAL_SPEED) {
            entity.setDx(MAX_HORIZONTAL_SPEED);
        } else if (entity.getDx() < -MAX_HORIZONTAL_SPEED) {
            entity.setDx(-MAX_HORIZONTAL_SPEED);
        }
    }

    public static void updateXForce(Entity entity) {
        entity.setForceX((float) (-Math.signum(entity.getDx()) * FRICTION * GRAVITY * entity.getMass()));
    }

    public static void updateXMomentum(Entity entity) {
        entity.setMomentumX((float) (bool2int(entity.isRight()) - bool2int(entity.isLeft())) * entity.getMovementStrength());
    }

    public static void updateYPosition(Entity entity) {
        entity.getHitBox().y += entity.getDy();
    }

    public static void updateYSpeed(Entity entity) {
        if (!entity.isAirborne()) entity.setDy(0);
        entity.setDy((entity.getDy() + (entity.getMomentumY() + entity.getForceY()) / entity.getMass()));
        if (Math.abs(entity.getDy()) <= 0.01f) entity.setDy(0);
        else if (entity.getDy() > MAX_VERTICAL_SPEED) {
            //Limit Falling Speed
            entity.setDy(MAX_VERTICAL_SPEED);
        } else if (entity.getDy() < -MAX_VERTICAL_SPEED * JUMP_MAX_SPEED_MULTIPLAYER) {
            entity.setDy(-MAX_VERTICAL_SPEED);
        }
    }

    public static void updateYForce(Entity entity) {
        entity.setForceY((float) bool2int(entity.isAirborne()) * GRAVITY * entity.getMass());
    }

    public static void updateYMomentum(Entity entity) {

        if (entity.isJump() && !entity.isAirborne()) {
            entity.setMomentumY(-entity.getJumpStrength());
        } else {
            entity.setMomentumY(0);
        }
    }
}
