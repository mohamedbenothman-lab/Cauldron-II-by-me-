package thd.gameobjects.movable;

import thd.game.managers.GamePlayManager;
import thd.game.utilities.GameView;
import thd.gameobjects.base.CollidingGameObject;

import java.awt.*;

/**
 * this is the class for the boss shots.
 */
class BossShot extends CollidingGameObject {
    private static final int SPEED = 8;
    private static final String SHOT_TEXT = "-"; // The string to display as the shot

    /**
     * constructor.
     *
     * @param gameView game view.
     * @param gamePlayManager game play manager.
     * @param startX the x of the starting position.
     * @param startY the y of the starting position.
     */
    BossShot(GameView gameView, GamePlayManager gamePlayManager, double startX, double startY) {
        super(gameView, gamePlayManager);
        position.updateCoordinates(startX, startY);
        width = 20;
        height = 20;
        size = 15;
        speedInPixel = SPEED;
        hitBoxOffsets(5, 5, 5, 5);
    }

    @Override
    public void updatePosition() {
        position.left(speedInPixel);
        if (position.getX() < 0) {
            gamePlayManager.destroyGameObject(this);
        }
    }

    @Override
    public void addToCanvas() {
        // Draw the shot as text instead of an image
        gameView.addTextToCanvas(SHOT_TEXT, position.getX(), position.getY(), width, true, Color.RED, 0, "droidsansmono.ttf");
    }

    @Override
    public void reactToCollisionWith(CollidingGameObject other) {
        if (other instanceof Pumkinball) {
            gamePlayManager.lifeLost();
            gamePlayManager.destroyGameObject(this);
        } else if (other instanceof Shot) {
            gamePlayManager.destroyGameObject(other);
            gamePlayManager.destroyGameObject(this);
        }
    }
}