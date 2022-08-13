package entities;

import main.Action;
import utilz.Movement.*;

import java.util.List;

import static utilz.Constants.Directions.*;
import static utilz.Constants.WorldConstants.*;


public abstract class Entity {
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
    }


    public void updatePosition() {
        updateMovementValues();
        moving = dx != 0.0 || dy != 0.0;
        x += dx;
        y += dy;
    }

    public void updateMovementValues() {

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
}

