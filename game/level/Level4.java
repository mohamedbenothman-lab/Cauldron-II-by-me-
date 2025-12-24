package thd.game.level;

import thd.game.managers.GamePlayManager;
import thd.gameobjects.movable.Pumkinball;

/**
 * Level 4: Introduces moving platforms and more enemies.
 */
public class Level4 extends Level {
    /**
     * the constructor.
     */
    public Level4() {
        name = "Level 4";
        number = 4;
        world = """
................
................
..B.....B.....B.
................
.P...P...P...P.
................
B......M....H...
................
E...E...E...E..
................
.............X..
""";
        worldOffsetColumns = 0;
        worldOffsetLines = 0;
        enemyCOunt = 5;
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