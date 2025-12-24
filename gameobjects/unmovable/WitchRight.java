package thd.gameobjects.unmovable;

import thd.game.managers.GamePlayManager;
import thd.game.utilities.GameView;
import thd.gameobjects.base.GameObject;

/**
 * this class is for the witch on the right.
 */
public class WitchRight extends GameObject {
    /**
     * this is the constructor.
     *
     * @param gameView for the display of the game object.
     * @param gamePlayManager for the gameplay interraction.
     */
    public WitchRight(GameView gameView, GamePlayManager gamePlayManager) {
        super(gameView, gamePlayManager);
        width = 150;
        height = 0;
        position.updateCoordinates(GameView.WIDTH - width - 10.0, 0.0);
        rotation = 0.0;
        size = 30.0;
    }
    @Override
    public void addToCanvas() {
        this.gameView.addImageToCanvas("witchright.png", this.position.getX(), this.position.getY(), this.size / 25.0, this.rotation);
    }
    @Override
    public String toString() {
        return "Object3" + position;
    }
}
