package thd.game.level;

import thd.game.managers.GamePlayManager;
import thd.gameobjects.movable.Pumkinball;

/**
 * The seventh and final level of the game.
 */
public class Level7 extends Level {
    /**
     * constructor.
     */
    public Level7() {
        name = "Level 7 - Boss Battle";
        number = 7;
        world = """
................
...I............
................
................
................
................
E.........E...E.
.....E..........
.P..............
""";
        worldOffsetColumns = 0;
        worldOffsetLines = 0;
    }

    @Override
    public void initializeLevel(GamePlayManager gameManager) {
        gameManager.destroyAllGameObjects();
        Pumkinball pumpkinball = gameManager.getPumkinball();
        pumpkinball.resetPosition();
        pumpkinball.getPosition().updateCoordinates(100, 300);
        pumpkinball.changeDifficulty(this.number);  // Use level number for difficulty
        if (Level.difficulty == Difficulty.EASY) {
            enemyCOunt = Math.max(1, enemyCOunt / 2);
        }
    }
}