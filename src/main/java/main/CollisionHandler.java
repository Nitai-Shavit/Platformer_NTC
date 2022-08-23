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
                playing.transferMap(1,100,100);
                break;

        }
    }

    public void collisionRight(Collision collision, Entity entity) {
        switch (collision) {
            case SOLID:
                entity.getHitBox().x = ((int) ((entity.getHitBox().x + entity.getHitBox().width / 2) / TILE_SIZE)) * TILE_SIZE + //Tile X Position
                        (int) (TILE_SIZE - entity.getHitBox().width) + // Offset of Entity Width to get actual position, Here in case width is bigger than a tile
                        (((int) (entity.getHitBox().width / TILE_SIZE)) * TILE_SIZE) - 1; // move tiles needed left so right side will touch wall
                entity.resetMovementX();
                break;
            case PORTAL:
                playing.transferMap(1,100,100);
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
                playing.transferMap(1,100,100);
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
                playing.transferMap(1,100,100);
                break;
        }
    }
}
