package thd.game.level;

import thd.game.managers.GamePlayManager;
import thd.gameobjects.movable.Pumkinball;

/**
 * this is the second level.
 */
public class Level2 extends Level {
    /**
     * the constructor.
     */
    public Level2() {
        name = "Level 2";
        number = 2;
        world = """
................
................
................
....H........B..
......B.........
..M......B....E.
E.......E.....E.
....E...........
................
""";

        worldOffsetColumns = 0;
        worldOffsetLines = 0;
        enemyCOunt = 4;
        background = "black";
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
