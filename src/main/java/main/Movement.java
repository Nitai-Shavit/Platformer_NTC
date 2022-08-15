package main;

import entities.Entity;
import entities.Player;

import static utilz.Constants.PlayerConstants.FALL;
import static utilz.Constants.PlayerConstants.JUMP;
import static utilz.Constants.WorldConstants.*;
import static utilz.Methods.*;

public class Movement {
    private Entity entity;
    private float xForce;
    private float yForce;
    private float xMomentum;
    private float yMomentum;
    private float dx, d2x;
    private float dy,d2y;

    public Movement(Entity entity) {
        this.entity = entity;

        this.dx = 0;
        this.dy = 0;
        this.d2x = 0;
        this.d2y = 0;
    }

    public void updateYPosition() {
        updateYSpeed();
        if (canMoveHere(entity.getHitBox().x, entity.getHitBox().y + dy, entity.getHitBox().width, entity.getHitBox().height, entity.getLevelData())) {
            entity.getHitBox().y += dy;

        } else {
            //Collision
            if (dy > 0) {
                //Falling
                System.out.println("Ouch my Legs");
                dy = 0;
            } else {
                //Hit Ceiling
                System.out.println("Ouch my head");
            }
            entity.getHitBox().y = getEntityYposRoofFloor(entity.getHitBox(), dy);
        }

    }

    public void updateXPosition() {
        if (!entity.isAirborne())
            updateXSpeed();
        if (canMoveHere(entity.getHitBox().x + dx, entity.getHitBox().y, entity.getHitBox().width, entity.getHitBox().height, entity.getLevelData())) {
            entity.getHitBox().x += dx;
        } else {
            entity.getHitBox().x = (getEntityXPosNextToWall(entity.getHitBox(), dx));
            dx = 0;
        }
        //System.out.println("Airborne="+entity.isAirborne()+"|can move="+canMoveHere(entity.getHitBox().x + dx, entity.getHitBox().y, entity.getHitBox().width, entity.getHitBox().height, entity.getLevelData()));
    }

    public void updateXSpeed() {
        calcXMomentum();
        calcXForce();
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
        dy = (dy + (yMomentum + yForce) / entity.getMass());
        if (Math.abs(dy) <= 0.001f) dy = 0;
        else if (dy > MAX_SPEED) {
            dy = MAX_SPEED;
        } else if (dy < -MAX_SPEED) {
//            dy = -MAX_SPEED;
        }
//        Debug:
//        System.out.println("Airborne="+entity.isAirborne()+"|dy="+dy+"|yforce="+yForce+"|ymomentum="+yMomentum);

    }

    public void calcYMomentum() {
        //Jump
        yMomentum = 0;
        if (!entity.isAirborne()) {
            yMomentum += -bool2int(entity.isUp()) * entity.getJumpStrength();
        }
    }


    public void calcYForce() {
        yForce = 0;
        yForce += bool2int(entity.isAirborne()) * GRAVITY * entity.getMass();
//        System.out.println("Airborne="+entity.isAirborne()+"|Gravity="+GRAVITY);
    }


    public float getDx() {
        return dx;
    }

    public float getD2x() {
        return d2x;
    }

    public float getDy() {
        return dy;
    }

    public float getD2y() {
        return d2y;
    }


}
