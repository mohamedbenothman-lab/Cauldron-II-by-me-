package thd.gameobjects.unmovable;

import thd.game.managers.GamePlayManager;
import thd.game.utilities.GameView;
import thd.gameobjects.base.CollidingGameObject;



/**
 * Represents an unmovable platform in the game.
 */
public class Platform extends CollidingGameObject {
    private final double x;
    private final double y;

    /**
     * Creates a platform at the specified position.
     *
     * @param gameView The GameView instance to display the platform on.
     * @param gamePlayManager for the gameplay interraction.
     * @param x The x-coordinate of the platform.
     * @param y The y-coordinate of the platform.
     */
    public Platform(GameView gameView, double x, double y, GamePlayManager gamePlayManager) {
        super(gameView, gamePlayManager);
        this.x = x;
        this.y = y;
        position.updateCoordinates(x, y);
        width = 700;
        height = 54;
        size = 30.0;
        rotation = 0.0;
        hitBoxOffsets(0, 0, 0, 0);
    }
    @Override
    public void addToCanvas() {
        gameView.addImageToCanvas("platform2.png", this.position.getX(), this.position.getY(), this.size / 30, this.rotation);
    }
    @Override
    public String toString() {
        return "Objekt 2" + String.valueOf(this.position);
    }

    @Override
    public void reactToCollisionWith(CollidingGameObject other) {
    }
}