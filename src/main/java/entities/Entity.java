package entities;

import main.Action;

import java.util.List;

public class Entity {
    private int x, y;
    int mass;
    int forceX, momentumX, velocityX, accelerationX;
    int forceY, momentumY, velocityY, accelerationY;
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

    public void updatePosition(){
        x += momentumX/mass;
        y += momentumY/mass;
        momentumX = 0;
        momentumY = 0;
    }
    public void addForceX(int force) {
        this.forceX += force;
    }

    public void addForceY(int force) {
        this.forceY += force;
    }

    public void addMomentumX(int momentum) {
        this.momentumX += momentum;
    }

    public void addMomentumY(int momentum) {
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
