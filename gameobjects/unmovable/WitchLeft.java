package thd.gameobjects.unmovable;

import thd.game.managers.GamePlayManager;
import thd.game.utilities.GameView;
import thd.gameobjects.base.GameObject;



/**
 * this is the witch on the left.
 */
public class WitchLeft extends GameObject {

    /**
     * the constructor.
     *
     * @param gameView for the display of the object.
     * @param gamePlayManager for the gameplay interraction.
     */
    public WitchLeft(GameView gameView, GamePlayManager gamePlayManager) {
        super(gameView, gamePlayManager);
        height =50;
        width = 0;
        position.updateCoordinates(height, width);
        rotation = 0;
        size = 30.0;
    }
    @Override
    public void addToCanvas() {
        this.gameView.addImageToCanvas("witchleft.png", position.getX(), position.getY(), size / 25.0, rotation);
    }
    @Override
    public String toString() {
        return "Object3" + position;
    }
}