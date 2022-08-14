package entities;

import main.Movement;

import static utilz.Constants.PlayerConstants.*;

public class Player extends Entity {
    private Movement movement;

    // CONSTRUCTOR
    public Player(int x, int y, int mass,int width_scale,int height_scale) {
        super(x, y, mass,width_scale,height_scale);
        this.spritePath = "player_sprites/";
        this.currentAction = IDLE;
        super.loadAnimations();
        this.movement = new Movement(this);
        this.movementStrength = 5;
        this.jumpStrength = 2;


    }


    public void updateMovementValues() {
        movement.updateXSpeed();
    }

    @Override
    public void update() {
        super.update();
    }


    //Getters


    //Setters

}



