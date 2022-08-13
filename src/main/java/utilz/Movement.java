package utilz;

import entities.Player;

import static utilz.Constants.WorldConstants.*;

public class Movement {
    float ySpeed;
    float xForce;
    float yForce;
    float xMomentum;
    Player player;

    public Movement(Player player) {
        this.player = player;
    }

    public void updateXSpeed() {
        calcXMomentum();
        calcXForce();
        player.setdX(player.getdX() + (xMomentum + xForce) / player.getMass());
    }

    public void calcXForce() {
        xForce=0;
        xForce += -Math.signum(player.getdX()) * FRICTION * GRAVITY * player.getMass();//Friction
    }

    public void calcXMomentum() {
        xMomentum=0;
        xMomentum += (bool2int(player.isRight()) - bool2int(player.isLeft())) * player.getMovementStrength();

    }

    public void calcYForce() {
        yForce += GRAVITY * player.getMass();
    }

    private int bool2int(boolean bool) {
        return bool ? 1 : 0;
    }

}
