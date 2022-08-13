package entities;

import main.Action;

public class Player extends Entity{

    public Player(int x, int y, int mass) {
    super(x,y,mass);
    this.movementStrength = 5;
    }

    public float getMovementStrength(){
        return this.movementStrength;
    }

}
