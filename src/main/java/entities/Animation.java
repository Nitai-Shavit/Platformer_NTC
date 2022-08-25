package entities;

import utilz.LoadSave;

import java.awt.image.BufferedImage;

public class Animation {
    private BufferedImage[] sprites;



    private int animationTime;
    private int entityId, animationId;
    private boolean creature;
    private int spriteLength;


    public Animation(int entityId, int animationId, int animationTime, boolean creature) {
        this.entityId = entityId;
        this.animationId = animationId;
        this.animationTime = animationTime;

        if (creature)
            loadAnimationCreature();
        else {
            loadAnimationProjectile();
        }
    }

    public void loadAnimationCreature() {
        BufferedImage atlas = LoadSave.getSpriteAtlas(LoadSave.CREATURE_SPRITE_DIR + "creature_" + entityId + "/anim_" + animationId + ".png");
        sprites = new BufferedImage[atlas.getWidth()/120];
        spriteLength = atlas.getWidth()/120;
        for (int i = 0; i < spriteLength; i++) {
            sprites[i] = atlas.getSubimage(i*120,0,120,80);
        }

    }
    public void loadAnimationProjectile() {
        BufferedImage atlas = LoadSave.getSpriteAtlas(LoadSave.PROJECTILE_SPRITE_DIR + "creature_" + entityId + "/anim_" + animationId + ".png");
        sprites = new BufferedImage[atlas.getWidth()/120];
        spriteLength = atlas.getWidth()/120;
        for (int i = 0; i < spriteLength; i++) {
            sprites[i] = atlas.getSubimage(i*120,0,120,80);
        }

    }

    public BufferedImage[] getSprites(){
        return this.sprites;
    }

    public int getSpriteLength() {
        return spriteLength;
    }

    public int getAnimationTime() {
        return animationTime;
    }


}
