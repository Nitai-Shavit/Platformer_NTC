package main;

import entities.Entity;
import gamestates.Playing;
import world.Collision;

import static main.Game.TILE_SIZE;

public class CollisionHandler {
    Playing playing;

    public CollisionHandler(Playing playing) {
        this.playing = playing;
    }

    public void collisionTop(Collision collision, Entity entity) {
        switch (collision) {
            case SOLID:
                entity.getHitBox().y = (int) ((entity.getHitBox().y) / TILE_SIZE) * TILE_SIZE;
                entity.resetMovementY();
                break;
            case PORTAL:
                playing.transferMap(1, 100, 100);
                break;

        }
    }

    public void collisionRight(Collision collision, Entity entity) {
        switch (collision) {
            case SOLID:
                entity.getHitBox().x = TILE_SIZE * ((int) ((entity.getHitBox().x + entity.getHitBox().width + entity.getDx()) / TILE_SIZE)) // Collided_Tile_X;
                -entity.getHitBox().width - 1;
                entity.resetMovementX();
                break;
            case PORTAL:
                playing.transferMap(1, 100, 100);
                break;
        }
    }

    public void collisionBottom(Collision collision, Entity entity) {
        switch (collision) {
            case SOLID:
                entity.getHitBox().y = (int) ((entity.getHitBox().y) / TILE_SIZE) * TILE_SIZE + (int) (TILE_SIZE - entity.getHitBox().height % TILE_SIZE) - 1;
                entity.resetMovementY();
                break;
            case PORTAL:
                playing.transferMap(1, 100, 100);
                break;
        }
    }

    public void collisionLeft(Collision collision, Entity entity) {
        switch (collision) {
            case SOLID:
                entity.getHitBox().x = (int) ((entity.getHitBox().x + (entity.getHitBox().width / 2)) / TILE_SIZE) * TILE_SIZE;
                entity.resetMovementX();
                break;
            case PORTAL:
                playing.transferMap(1, 100, 100);
                break;
        }
    }
}
