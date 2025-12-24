package thd.screens;

/**
 * this class is for the msgs that will be showin in the game.
 */
public class GameInfo {
    /**
     * game title.
     */
    public static final String TITLE = "Cauldron II"; // Example name
    /**
     * game discription.
     */
    public static final String DESCRIPTION = """
        Beende jedes Level und versuche dabei, jeden möglichen Gegner zu töten.
        """;
    /**
     * game controls description.
     */
    public static final String CONTROLS = """
        Controls:
        - WASD : Move character
        - Space: Jump
        - ESC: Return to menu
        """;

    /**
     * Difficulty Options (matching your Difficulty enum).
     */
    public static final String VICTORY_MESSAGE = "Glückwunsch! Du hast gewonnen!\nPunkte";
    /**
     * game Over message.
     */
    public static final String GAME_OVER_MESSAGE = "Game Over!\nPunkte";
    /**
     * level complete msg.
     */
    public static final String LEVEL_COMPLETE = "Level Complete!";
}