package thd.gameobjects.movable;

import thd.gameobjects.base.MovementPattern;
import thd.gameobjects.base.Position;

/**
 * A movement pattern where the object moves horizontally back and forth.
 */
class LinearMovementPattern extends MovementPattern {
    private final int x;
    private final int y;
    private double speedInPixels;
    private Position currentPosition;
    private final double minX;
    private final double maxX;

    /**
     * Constructs a LinearMovementPattern with horizontal back-and-forth movement.
     *
     * @param x is for the position (the x of the position).
     *
     * @param y is also for the Postion.
     */
    LinearMovementPattern(int x, int y) {
        super();
        this.x = x;
        this.y = y;
        speedInPixels = 5;

        currentPosition = new Position(x, y);

        minX = x - 150;
        maxX = x + 150;
    }

    /**
     * Returns the starting position.
     *
     * @return the initial Position.
     */
    @Override
    protected Position startPosition() {
        return currentPosition;
    }

    /**
     * Returns the next horizontal position for the object,
     * reversing direction when bounds are reached.
     *
     * @return the next Position.
     */
    @Override
    protected Position nextPosition() {
        double newX = currentPosition.getX() + speedInPixels;

        // Reverse direction if hitting bounds
        if (newX < minX || newX > maxX) {
            speedInPixels = -speedInPixels;
            newX = currentPosition.getX() + speedInPixels;
        }

        currentPosition = new Position(newX, currentPosition.getY());
        return currentPosition;
    }
}
