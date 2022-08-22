package main;

import entities.Entity;

import static utilz.Constants.WorldConstants.*;
import static utilz.Methods.*;

public class Movement {
    private final Entity entity;
    private float xForce;
    private float yForce;
    private float xMomentum;
    private float yMomentum;
    private float dx;
    private final float d2x;
    private float dy;
    private final float d2y;

    public Movement(Entity entity) {
        this.entity = entity;
        this.dx = 0;
        this.dy = 0;
        this.d2x = 0;
        this.d2y = 0;
    }

    public void updateYPosition() {
        updateYSpeed();
        if (canMoveHere(entity.getHitBox().x, entity.getHitBox().y + dy, entity.getHitBox().width, entity.getHitBox().height, entity.getMap())) {
            entity.getHitBox().y += dy;
        } else {
            //Collision
            //TODO: do something about this
            if (dy >= 0) {
                //Falling
//                System.out.println("Ouch my Legs");
            } else {
                //Hit Ceiling
//                System.out.println("Ouch my head");
            }
            dy = 0;
            entity.getHitBox().y = getEntityYposRoofFloor(entity.getHitBox(), dy);
        }

    }

    public void updateXPosition() {
        updateXSpeed();
        if (canMoveHere(entity.getHitBox().x + dx, entity.getHitBox().y, entity.getHitBox().width, entity.getHitBox().height, entity.getMapid())) {
            entity.getHitBox().x += dx;
        } else {
            entity.getHitBox().x = (getEntityXPosNextToWall(entity.getHitBox(), dx));
//            if (dx > 0) System.out.println("OUCH MY RIGHT SIDE");
//            else System.out.println("OUCHIE MY LEFT SIDE");
        }
    }

    public void updateXSpeed() {
        calcXForce();
        calcXMomentum();
        dx = (dx + (xMomentum + xForce) / entity.getMass());
        if (Math.abs(dx) <= 0.001f) dx = 0;
        else if (dx > MAX_SPEED) {
            dx = MAX_SPEED;
        } else if (dx < -MAX_SPEED) {
            dx = -MAX_SPEED;
        }
    }


    public void calcXForce() {
        xForce = 0;
        xForce += -Math.signum(dx) * FRICTION * GRAVITY * entity.getMass();//Friction
    }

    public void calcXMomentum() {
        xMomentum = (bool2int(entity.isRight()) - bool2int(entity.isLeft())) * entity.getMovementStrength();
    }

    public void updateYSpeed() {
        calcYMomentum();
        calcYForce();
        if (!entity.isAirborne()) dy = 0;
        dy = (dy + (yMomentum + yForce) / entity.getMass());
        if (Math.abs(dy) <= 0.01f) dy = 0;
        else if (dy > MAX_FALL_SPEED) {
            //Limit Falling Speed
            dy = MAX_SPEED;
        }
//        else if (dy < -MAX_SPEED) {
//            //Limit Upwards Speed
//            dy = -MAX_SPEED;
//        }
//        Debug:
//        System.out.println("Airborne="+entity.isAirborne()+"|dy="+dy+"|yforce="+yForce+"|ymomentum="+yMomentum);

    }

    public void calcYMomentum() {
        //Jump
        yMomentum = 0;
        if (entity.isJump() && !entity.isAirborne()) {
            yMomentum += -entity.getJumpStrength();
        }
    }


    public void calcYForce() {
        yForce = 0;
        if (entity.isAirborne()) {
            yForce += bool2int(entity.isAirborne()) * GRAVITY * entity.getMass();
        }
//        System.out.println("Airborne="+entity.isAirborne()+"|Gravity="+GRAVITY);
    }

    public float getDx() {
        return dx;
    }

    public float getDy() {
        return dy;
    }

}
