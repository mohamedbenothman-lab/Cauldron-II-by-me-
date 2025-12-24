package thd.game.managers;

/**
 * this exception class is for the number of the game objects.
 */

public class TooManyGameObjectsException extends RuntimeException {
    TooManyGameObjectsException(String message) {
        super(message);
    }
}
