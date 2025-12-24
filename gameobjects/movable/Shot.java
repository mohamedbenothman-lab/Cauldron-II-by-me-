package thd.gameobjects.movable;

import thd.game.managers.GamePlayManager;
import thd.game.utilities.GameView;
import thd.gameobjects.base.CollidingGameObject;

import java.awt.*;


/**
 * this class generates shots.
 */
class Shot extends CollidingGameObject {
    private int id;
    /**
     * this is the constructor
     *
     * @param gameView the game view for displaying the shot
     * @param gamePlayManager the manager for gameplay interactions
     * @param posX the x-coordinate where the shot should start
     * @param posY the y-coordinate where the shot should start
     */
    Shot(GameView gameView, GamePlayManager gamePlayManager, double posX, double posY) {
        super(gameView, gamePlayManager);
        position.updateCoordinates(posX, posY);
        speedInPixel = 5;
        width = 10;
        height = 5;
        hitBoxOffsets(0, 0, 0, 0);
        id = gameView.playSound("shots.wav", false);
    }

    @Override
    public void addToCanvas() {
        gameView.addOvalToCanvas(
                position.getX(), position.getY(), width, height, 2, true, Color.YELLOW);
    }

    @Override
    public void updatePosition() {
        position.updateCoordinates(position.getX() + speedInPixel, position.getY());
    }

    @Override
    public void updateStatus() {
        // Self-destruct when moving off-screen
        if (position.getX() > gameView.WIDTH || position.getX() + width < 0 || position.getY() > gameView.HEIGHT || position.getY() + height < 0) {
            gamePlayManager.destroyGameObject(this);
        }
    }

    @Override
    public void reactToCollisionWith(CollidingGameObject other) {
        if (other instanceof BossShot) {
            gamePlayManager.destroyGameObject(other); // Destroy boss shot
            gamePlayManager.destroyGameObject(this);  // Destroy player shot
        } else if (other instanceof Boss || other instanceof Bat || other instanceof Enemie1) {
            gamePlayManager.addPoints(10); // Points for hitting enemies
            gamePlayManager.destroyGameObject(other); // Destroy enemy
            gamePlayManager.destroyGameObject(this);  // Destroy player shot
        }
    }
}