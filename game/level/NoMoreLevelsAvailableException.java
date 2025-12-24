package thd.game.level;

/**
 * this class is for the available levels in the game.
 */
public class NoMoreLevelsAvailableException extends RuntimeException {
    /**
     * constructor.
     *
     * @param message the message that the terminal will print.
     */
    public NoMoreLevelsAvailableException(String message) {
        super(message);
    }
}
