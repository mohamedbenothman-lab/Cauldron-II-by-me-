package thd.gameobjects.base;

import java.util.Random;

/**
 * this class is the main class for the Movements.
 */
public abstract class MovementPattern {
    protected final Random random;

    /**
     * this is the costructor .
     */
    protected MovementPattern() {
        random = new Random();
    }

    /**
     * this method is for generating the start position of the Object
     *
     * @return the starting position (position (0, 0)).
     */
    protected Position startPosition() {
        return new Position(0, 0);
    }

    /**
     * this methode is for generating the next position of the object.
     *
     * @return the next position needed for the movement pattern.
     */
    protected Position nextPosition() {
        return new Position(0, 0);
    }
}
