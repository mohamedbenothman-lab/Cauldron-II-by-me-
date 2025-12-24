package thd.game.level;

import thd.game.managers.GamePlayManager;
import thd.gameobjects.movable.Pumkinball;

/**
 * Level 5: Features narrow platforms and hidden traps.
 */
public class Level5 extends Level {
    /**
     * this is the constructor.
     */
    public Level5() {
        name = "Level 5";
        number = 5;
        world = """
................
................
......B.........
B........B.....E
.E...E.E.......
...B.........EH.
...M........X...
..E........E....
................
................
................
""";
        worldOffsetColumns = 0;
        worldOffsetLines = 0;
        enemyCOunt = 6;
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