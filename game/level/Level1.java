package thd.game.level;

import thd.game.managers.GamePlayManager;
import thd.gameobjects.movable.Pumkinball;

/**
 * this is the first level.
 */

public class Level1 extends Level {

    /**
     *  constructor.
     */

    public Level1() {
        name = "Level 1";
        number = 1;
        //the string needs to be 16X12
        world = """
................
................
................
....B........B..
......B.........
..M......B.E...
P.......E.....E
................
.....B.........
""";

        worldOffsetColumns = 0;
        worldOffsetLines = 0;
        enemyCOunt = 3;
        background = "black";

    }

    @Override
    public void initializeLevel(GamePlayManager gameManager) {
        gameManager.destroyAllGameObjects();
        Pumkinball pumpkinball = gameManager.getPumkinball();
        pumpkinball.resetPosition();
        pumpkinball.getPosition().updateCoordinates(100, 300);
        pumpkinball.changeDifficulty(this.number);
        if (Level.difficulty == Difficulty.EASY) {
            enemyCOunt = Math.max(1, enemyCOunt / 2);
        }
    }
}
