package entities;

import gamestates.Playing;
import main.Action;
import main.Movement;
import utilz.LoadSave;
import utilz.Methods;
import world.GameMap;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;

import static gamestates.Playing.DEBUG;
import static main.Game.SCALE;
import static utilz.Constants.PlayerConstants.*;


public abstract class Entity {

    protected BufferedImage[][] animations;
    protected int aniTick, aniIndex, aniSpeed = 10;
    protected int currentAction;
    protected int x, y; //  X,Y position in Screen
    protected float dx;
    protected float dy;

    protected float forceX;
    protected float forceY;
    protected float momentumX;
    protected float momentumY;
    protected int width, height; // Width and Height of sprite
    protected float xDrawOffset, yDrawOffset; // Offset between topleft corner of sprite and top left of actual character.
    float mass; // Mass Of Entity , affects movement.
    float movementStrength; // how much momentum you put into horizontal movement.
    float jumpStrength; // How much momentum you put into Jumping
    boolean moving, attacking; // Current Action state.
    protected boolean left, right, down, jump; // current direction action.
    protected boolean airborne; // if entity in air. (not on ground)
    protected Rectangle2D.Float hitBox; //  entity's hitbox
    protected float entityScaling; // Scales how big the entity is , including hitbox.
    private boolean facingLeft = false; // if character last faced left or right (Visual).

    List<Action> actions;

    //Constructor
    public Entity(int x, int y, int mass, int width, int height, float entityScaling) {
        this.x = x;
        this.y = y;
        this.width = (int) (width * entityScaling);
        this.height = (int) (height * entityScaling);
        this.mass = mass;
    }

    // Debug function, draws entity's hitbox.
    protected void drawHitBox(Graphics g, int xMapOffset, int yMapOffset) {
        //Debug HitBox
        g.setColor(Color.red);
        g.drawRect((int) hitBox.x - xMapOffset, (int) hitBox.y - yMapOffset, (int) hitBox.width, (int) hitBox.height);
    }

    /**
     * Initializes entity's hitbox
     *
     * @param x
     * @param y
     * @param width
     * @param height
     */
    protected void initHitbox(float x, float y, int width, int height) {
        hitBox = new Rectangle2D.Float(x, y, width, height);
    }

    /**
     * does all necesseray updates of entity.
     */
    public void update() {
        updateSpeed();
        updateAnimationTick();
        setAnimation();
    }

    /**
     * Calculates and update anything related to the movement of the entity.
     */
    public void updateSpeed() {

        Movement.updateXForce(this);
        Movement.updateXMomentum(this);
        Movement.updateXSpeed(this);

        Movement.updateYForce(this);
        Movement.updateYMomentum(this);
        Movement.updateYSpeed(this);

        moving = dx != 0.0 || dy != 0.0;
    }


    /**
     * loads animations from res/player_sprites
     */
    void loadAnimations() {

        animations = new BufferedImage[30][12];

        File[] files = new File("src/main/res/player_sprites").listFiles();
        int i = 0;
        assert files != null;
        for (File file : files) {
            if (file.isFile()) {
                BufferedImage img = LoadSave.getSpriteAtlas(LoadSave.PLAYER_ATLAS_DIR, file.getName());
                int animation_length = img.getWidth() / 120; // Size of every Animation Frame is 120*80
                for (int j = 0; j < animation_length; j++) {
                    animations[i][j] = img.getSubimage(120 * j, 0, 120, 80);
                }
                i++;
            }
        }
    }

    /**
     * Resets all movement directions.
     */
    public void resetDirBooleans() {
        left = false;
        right = false;
        down = false;
        jump = false;
    }

    /**
     * renders/draws anything related to the entity.
     *
     * @param g
     * @param xMapOffset
     * @param yMapOffset
     */
    public void render(Graphics g, int xMapOffset, int yMapOffset) {
        BufferedImage image = animations[currentAction][aniIndex];

        if (dx < 0)
            facingLeft = true;
        else if (dx > 0) {
            facingLeft = false;
        }
        if (facingLeft) {
            g.drawImage(image, (int) (hitBox.x - xDrawOffset + (width - 18) * SCALE) - xMapOffset, (int) (hitBox.y - yDrawOffset) - yMapOffset, -(int) (width * SCALE), (int) (SCALE * height), null);
        } else
            g.drawImage(image, (int) (hitBox.x - xDrawOffset) - xMapOffset, (int) (hitBox.y - yDrawOffset) - yMapOffset, (int) (width * SCALE), (int) (SCALE * height), null);

        if (Playing.DEBUG)
            drawHitBox(g, xMapOffset, yMapOffset);
    }
    // TODO: NEED TO BE MOVED TO ANIMATION

    private void setAnimation() {
        int startAni = currentAction;
        currentAction = (moving) ? RUN : IDLE;
        if (airborne)
            currentAction = (dy < 0) ? JUMP : FALL;
        if (attacking) {
            currentAction = ATTACK_1_NM;
        }
        if (startAni != currentAction)
            resetAniTick();
    }

    private void updateAnimationTick() {
        aniTick++;
        if (aniTick >= aniSpeed) {
            aniTick = 0;
            aniIndex++;
            if (aniIndex >= getSpriteAmount(this.currentAction)) {
                aniIndex = 0;
                attacking = false;
            }
        }
    }

    private void resetAniTick() {
        aniTick = 0;
        aniIndex = 0;
    }
    // END OF NEEDED TO BE MOVED TO ANIMATION

    /**
     * Resets all movement values on the X direction.
     */
    public void resetMovementX() {
        this.dx = 0;
        this.forceX = 0;
        this.momentumX = 0;
    }

    /**
     * Resets all movement values on the X direction.
     */
    public void resetMovementY() {
        this.dy = 0;
        this.forceY = 0;
        this.momentumY = 0;
    }

    // Setters
    public void setX(float x) {
        this.hitBox.x = x * SCALE;
    }

    public void setY(float y) {
        this.hitBox.y = y * SCALE;
    }

    public void setMoving(boolean moving) {
        this.moving = moving;
    }

    public void setAttacking(boolean attacking) {
        this.attacking = attacking;
    }

    public void setLeft(boolean left) {
        this.left = left;
    }

    public void setJump(boolean jump) {
        this.jump = jump;
    }

    public void setRight(boolean right) {
        this.right = right;
    }

    public void setDown(boolean down) {
        this.down = down;
    }

    public void setCurrentAction(int currentAction) {
        this.currentAction = currentAction;
    }

    public boolean isAirborne() {
        return airborne;
    }

    public void setAirborne(boolean airborne) {
        this.airborne = airborne;
    }

    public void setDx(float dx) {
        this.dx = dx;
    }

    public void setDy(float dy) {
        this.dy = dy;
    }

    public void setForceX(float forceX) {
        this.forceX = forceX;
    }

    public void setForceY(float forceY) {
        this.forceY = forceY;
    }

    public void setMomentumX(float momentumX) {
        this.momentumX = momentumX;
    }

    public void setMomentumY(float momentumY) {
        this.momentumY = momentumY;
    }

    //  Getters

    public float getDx() {
        return dx;
    }

    public float getMomentumX() {
        return momentumX;
    }

    public float getMomentumY() {
        return momentumY;
    }

    public float getForceX() {
        return forceX;
    }

    public float getForceY() {
        return forceY;
    }

    public float getDy() {
        return dy;
    }

    public int getCurrentAction() {
        return currentAction;
    }

    public Rectangle2D.Float getHitBox() {
        return hitBox;
    }

    public boolean isLeft() {
        return left;
    }

    public boolean isJump() {
        return jump;
    }

    public boolean isRight() {
        return right;
    }

    public boolean isDown() {
        return down;
    }

    public boolean isMoving() {
        return moving;
    }

    public boolean isAttacking() {
        return attacking;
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

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }
}

