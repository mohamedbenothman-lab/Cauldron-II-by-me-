package thd.game.level;
import thd.game.managers.GamePlayManager;

/**
 * this is the main class of the levels.
 */
public class Level {
    /**
     * here we initialize the difficulty to the level.
     */
    public static Difficulty difficulty = Difficulty.STANDARD;
    /**
     * the name of the level.
     */
    public String name;
    /**
     * the number of the level.
     */
    protected int number;
    /**
     * the representation of the level.
     */
    public String world;
    /**
     * the offset columns of the level.
     */
    protected int worldOffsetColumns;
    /**
     * the offset lines of the level.
     */
    protected int worldOffsetLines;
    /**
     * the enemie count because each level have enemie countes.
     */
    protected int enemyCOunt;
    /**
     * this is the background color or image.
     */
    protected String background;

    /**
     * this methode will initialize the level and we need to implement each object in this methode so it need to be overriden.
     *
     * @param gameManager this is the gamePlayManager.
     */
    public void initializeLevel(GamePlayManager gameManager) {
        if (difficulty == Difficulty.EASY) {
            enemyCOunt = Math.max(1, enemyCOunt / 2);
        }
    }
}
