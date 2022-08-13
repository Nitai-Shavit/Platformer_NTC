package entities;

import main.Action;

import java.util.List;

public class Entity {
    private int x, y;
    float mass;
    float forceX, momentumX, velocityX, accelerationX;
    float forceY, momentumY, velocityY, accelerationY;
    float movementStrength;
    List<Action> actions;

    public Entity(int x, int y, int mass) {
        this.x = x;
        this.y = y;
        this.mass = mass;
        forceX = 0;
        forceY = 0;
        momentumX = 0;
        momentumY = 0;
        velocityX = 0;
        velocityY = 0;
        accelerationX = 0;
        accelerationY = 0;
    }

    public Entity() {

    }

    public void updatePosition() {

        velocityX += momentumX / mass + accelerationX;
        accelerationX -= velocityX * 0.15;
        velocityY += momentumY / mass + accelerationY;
        x += velocityX;
        y += velocityY;
        momentumX = 0;
        momentumY = 0;
    }

    public void addForceX(float force) {
        this.forceX += force;
    }

    public void addForceY(float force) {
        this.forceY += force;
    }

    public void addMomentumX(float momentum) {
        this.momentumX += momentum;
    }

    public void addMomentumY(float momentum) {
        this.momentumY += momentum;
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


}
