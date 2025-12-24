package thd.game.managers;

import thd.game.utilities.GameView;

/**
 * this class is for the exercise 7.
 */
public class WorldShiftManager extends UserControlledGameObjectPool{
    /**
     * constructor.
     *
     * @param gameView this is for the appearance of the game.
     */
    WorldShiftManager(GameView gameView) {
        super(gameView);
    }
}
