package thd.game.level;
import thd.game.managers.GamePlayManager;
import thd.gameobjects.movable.Pumkinball;

/**
 * The sixth level of the game.
 */
public class Level6 extends Level {
    /**
     * constructor.
     */
    public Level6() {
        name = "Level 6 - Lava Challenge";
        number = 6;
        world = """
................
....L....L....L.
................
..B....H.B...B..
.L..........L...
.....B.M......B.
E....L.....E..E.
................
..P............
""";
        worldOffsetColumns = 0;
        worldOffsetLines = 0;
        background = "red";  // Lava-themed background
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