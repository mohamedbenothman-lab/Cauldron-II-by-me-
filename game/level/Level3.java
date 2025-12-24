package thd.game.level;

import thd.game.managers.GamePlayManager;
import thd.gameobjects.movable.Pumkinball;

/**
 * level 3 of the game.
 */
public class Level3 extends Level {
    /**
     * constructor.
     */
    public Level3() {
        name = "Level3";
        number = 3;
        world = """
........B......
...............
.....P.....P...
..............X
.......M.......
....B......B...
P...........P..
...............
...............
...............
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
        pumpkinball.changeDifficulty(this.number);  // Use level number for difficulty
        if (Level.difficulty == Difficulty.EASY) {
            enemyCOunt = Math.max(1, enemyCOunt / 2);
        }
    }
}
