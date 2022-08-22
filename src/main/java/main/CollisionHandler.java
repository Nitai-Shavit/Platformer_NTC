package main;

import entities.Entity;

import static main.Game.TILE_SIZE;

public class CollisionHandler {

    /**
     * activates solid property of tiles when the player moves right into the tile.
     * @param entity
     */
    public static void SolidCollisionRight(Entity entity) {
        entity.getHitBox().x = ((int) ((entity.getHitBox().x + entity.getHitBox().width / 2) / TILE_SIZE)) * TILE_SIZE + //Tile X Position
                (int) (TILE_SIZE - entity.getHitBox().width) + // Offset of Entity Width to get actual position, Here in case width is bigger than a tile
                (((int) (entity.getHitBox().width / TILE_SIZE)) * TILE_SIZE) - 1; // move tiles needed left so right side will touch wall
        entity.resetMovementX();
    }

    /**
     * activates solid property of tiles when the player moves left into the tile.
     * @param entity
     */
    public static void SolidCollisionLeft(Entity entity) {
        entity.getHitBox().x = (int) ((entity.getHitBox().x + (entity.getHitBox().width / 2)) / TILE_SIZE) * TILE_SIZE;
        entity.resetMovementX();
    }

    /**
     * activates solid property of tiles when the player moves up into the tile.
     * @param entity
     */
    public static void SolidCollisionTop(Entity entity) {
        entity.getHitBox().y = (int) ((entity.getHitBox().y) / TILE_SIZE) * TILE_SIZE;
        entity.resetMovementY();
    }

    /**
     * activates solid property of tiles when the player moves down into the tile.
     * @param entity
     */
    public static void SolidCollisionBottom(Entity entity) {
        entity.getHitBox().y = (int) ((entity.getHitBox().y) / TILE_SIZE) * TILE_SIZE + (int) (TILE_SIZE - entity.getHitBox().height % TILE_SIZE) - 1;
        entity.resetMovementY();
    }

}
