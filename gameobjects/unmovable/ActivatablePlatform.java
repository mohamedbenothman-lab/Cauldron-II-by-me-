package thd.gameobjects.unmovable;

import thd.game.managers.GamePlayManager;
import thd.game.utilities.GameView;
import thd.gameobjects.base.ActivatableGameObject;
import thd.gameobjects.base.CollidingGameObject;



/**
 * Represents a special type of platform in the game (red platform).
 */
public class ActivatablePlatform extends CollidingGameObject implements ActivatableGameObject {
    private final double x;
    private final double y;
    private boolean active;

    /**
     * Creates a special platform at the specified position.
     *
     * @param gameView        The GameView instance to display the platform on.
     * @param gamePlayManager for the gameplay interraction.
     * @param x               The x-coordinate of the platform.
     * @param y               The y-coordinate of the platform.
     */
    public ActivatablePlatform(GameView gameView, GamePlayManager gamePlayManager, double x, double y) {
        super(gameView, gamePlayManager);
        this.x = x;
        this.y = y;
        position.updateCoordinates(x, y);
        width = 150.0;
        height = 33.0;
        size = 30.0;
        rotation = 0.0;
        hitBoxOffsets(0, 0, 0, 0);
        active = true;
    }

    @Override
    public void addToCanvas() {
        gameView.addImageToCanvas("platform1.png", position.getX(), position.getY(), size / 30, rotation);
    }

    @Override
    public void updateStatus() {

    }

    @Override
    public String toString() {
        return "Objekt 3" + String.valueOf(position);
    }

    @Override
    public void reactToCollisionWith(CollidingGameObject other) {
    }
    @Override
    public void activate(){
        active = true;
    }

    @Override
    public void deactivate() {
        active = false;
    }

    @Override
    public boolean isActivated() {
        return active;
    }
}