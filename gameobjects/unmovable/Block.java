package thd.gameobjects.unmovable;

import thd.game.managers.GamePlayManager;
import thd.game.utilities.GameView;
import thd.gameobjects.base.CollidingGameObject;



/**
 * Represents a block object in the game.
 */
public class Block extends CollidingGameObject {
    /**
     * Creates a block at a default position.
     *
     * @param gameView The GameView instance to display the block on.
     *  @param gamePlayManager for the gameplay interraction.
     */
    public Block(GameView gameView, GamePlayManager gamePlayManager) {
        super(gameView, gamePlayManager);
        height = 1000;
        width = 110;
        position.updateCoordinates(10, 100);
        size = 30.0;
        rotation = 0.0;
        hitBoxOffsets(0, 0, 0, 0);
    }

    @Override
    public void reactToCollisionWith(CollidingGameObject other) {
    }
    @Override
    public void addToCanvas() {
        gameView.addImageToCanvas("block.png", position.getX(), position.getY(), size / 30, rotation);
    }
    @Override
    public String toString() {
        return "Objekt 3" + position;
    }
}
