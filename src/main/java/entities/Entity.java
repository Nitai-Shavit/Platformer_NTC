package entities;

import main.Action;
import main.Game;
import main.Movement;
import utilz.LoadSave;
import world.GameMap;
import world.Tile;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;

import static main.Game.SCALE;
import static utilz.Constants.Directions.*;
import static utilz.Constants.PlayerConstants.*;
import static utilz.Methods.*;


public abstract class Entity {

    protected BufferedImage[][] animations;
    protected int aniTick, aniIndex, aniSpeed = 10;
    protected int currentAction;
    protected int x, y;
    protected int width, height;
    float mass;
    float movementStrength;
    float jumpStrength;
    boolean moving, attacking;
    int direction = None;
    protected boolean left, up, right, down, jump;
    protected boolean Airborne;
    protected Rectangle2D.Float hitBox;
    protected Movement movement;
    protected float entityScaling;


    private GameMap gameMap;

    protected float xDrawOffset;
    protected float yDrawOffset;

    List<Action> actions;

    public Entity(int x, int y, int mass, int width, int height, float entityScaling) {
        this.x = x;
        this.y = y;
        this.width = (int) (width * entityScaling);
        this.height = (int) (height * entityScaling);
        this.mass = mass;
        this.movement = new Movement(this);
    }

    protected void drawHitBox(Graphics g) {
        //Debug HitBox
        g.setColor(Color.red);
        g.drawRect((int) hitBox.x, (int) hitBox.y, (int) hitBox.width, (int) hitBox.height);
    }

    protected void initHitbox(float x, float y, int width, int height) {
        hitBox = new Rectangle2D.Float(x, y, width, height);
    }


    public Rectangle2D.Float getHitBox() {
        return hitBox;
    }

    public void update() {
        updatePosition();
        updateAnimationTick();
        setAnimation();
    }


    public void updatePosition() {
        updateAirborne();
        movement.updateYPosition();
        movement.updateXPosition();

        moving = movement.getDx() != 0.0 || movement.getDy() != 0.0;
    }

    // loads animations from res/player_sprites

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

    public void render(Graphics g) {

        BufferedImage image = animations[currentAction][aniIndex];
        if (movement.getDx() < 0) {
            g.drawImage(image, (int) (hitBox.x - xDrawOffset + (width - 18) * SCALE), (int) (hitBox.y - yDrawOffset), -(int) (width * SCALE), (int) (SCALE * height), null);
        } else
            g.drawImage(image, (int) (hitBox.x - xDrawOffset), (int) (hitBox.y - yDrawOffset), (int) (width * SCALE), (int) (SCALE * height), null);

        drawHitBox(g);
    }

    private void setAnimation() {
        int startAni = currentAction;
        currentAction = (moving) ? RUN : IDLE;
        if (Airborne)
            currentAction = (movement.getDy() < 0) ? JUMP : FALL;
        if (attacking) {
            currentAction = ATTACK_1;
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

    public void loadMap(GameMap gameMap) {
        this.gameMap = gameMap;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public void setX(float x) {
        this.hitBox.x = x * SCALE;
    }

    public void setY(float y) {
        this.hitBox.y = y * SCALE;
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
        jump = false;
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

    public int getCurrentAction() {
        return currentAction;
    }

    public boolean isLeft() {
        return left;
    }

    public boolean isUp() {
        return up;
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

    public void setLeft(boolean left) {
        this.left = left;
    }

    public void setJump(boolean jump) {
        this.jump = jump;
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

    public GameMap getMap() {
        return gameMap;
    }

    public void setCurrentAction(int currentAction) {
        this.currentAction = currentAction;
    }

    public boolean isAirborne() {
        return Airborne;
    }

    public void updateAirborne() {
        Airborne = !isOnGround(hitBox, gameMap);
    }

    public void setAirborne(boolean Airborne) {
        this.Airborne = Airborne;
    }


    public GameMap getGameMap() {
        return gameMap;
    }

    public void setGameMap(GameMap gameMap) {
        this.gameMap = gameMap;
    }
}

