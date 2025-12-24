package thd.gameobjects.base;

import thd.game.utilities.GameView;

import java.util.Objects;

/**
 * Represents the position of an object in the game.
 * The position includes the X and Y coordinates that can be used
 * to place an object on the game canvas. {@link GameView}
 *
 * @see GameView
 */
public class Position {
    private double x;
    private double y;

    /**
     * Creates a position at (0, 0).
     */
    public Position() {
        this(0, 0);
    }

    /**
     * Creates a position at (x, y).
     *
     * @param x X-coordinate in the window.
     * @param y Y-coordinate in the window.
     */
    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Returns the X-coordinate.
     *
     * @return X-coordinate.
     */
    public double getX() {
        return x;
    }

    /**
     * Returns the Y-coordinate.
     *
     * @return Y-coordinate.
     */
    public double getY() {
        return y;
    }

    /**
     * Updates this position to the coordinates of the given position.
     *
     * @param other Another position.
     */
    public void updateCoordinates(Position other) {
        x = other.x;
        y = other.y;
    }

    /**
     * Updates this position to the coordinates of the new position.
     *
     * @param x X-coordinate in the window.
     * @param y Y-coordinate in the window.
     */
    public void updateCoordinates(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the position the specified number of pixels to the right.
     *
     * @param pixel Number of pixels.
     */
    public void right(double pixel) {
        x += pixel;
    }
    /**
     * Moves the position the specified number of pixels to the left.
     *
     * @param pixel Number of pixels.
     */
    public void left(double pixel) {
        x -= pixel;
    }

    /**
     * Moves the position the specified number of pixels up.
     *
     * @param pixel Number of pixels.
     */
    public void up(double pixel) {
        y -= pixel;
    }
    /**
     * Moves the position the specified number of pixels down.
     *
     * @param pixel Number of pixels.
     */
    public void down(double pixel) {
        y += pixel;
    }

    @Override
    public String toString() {
        return "Position (" + (int) Math.round(x) + ", " + (int) Math.round(y) + ")";
    }
    /**
     * this mehtode calculates the Euclidean distance between this position and another position and the distance is the 2D ligne between the position and the other one.
     *
     * @param other the distance of the other object/point.
     *
     * @return it returns the distance using the Euclidean distance formula.
     */
    public double distance(Position other) {
        return Math.sqrt(Math.pow(x - other.getX(), 2) + Math.pow(y - other.getY(), 2));
    }

    /**
     * Moves towards the given position with the given speed.
     * This ensures smooth, even movement in any direction,
     * avoiding diagonal speed increases.
     *
     * @param other Another position to move toward.
     *
     * @param speedInPixel  Speed of movement in a single frame.
     */
    public void moveToPosition(Position other, double speedInPixel) {
        double distance = distance(other);
        if (distance <= speedInPixel) {
            updateCoordinates(other);
        } else {
            right((other.getX() - getX()) / distance * speedInPixel);
            down((other.getY() - getY()) / distance * speedInPixel);
        }
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Position other = (Position) obj;
        return Double.compare(other.x, this.x) == 0 && Double.compare(other.y, this.y) == 0;
    }
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    /**
     * this methode is for comparing the two paramters of the position of the giving object and their diff is going to be 10^-5.
     *
     * @param other is the position of the other object thet we want to compare it with our object's position.
     * @return it returns true or false true being they are similar and false being thei are not.
     */
    public boolean similarTo(Position other) {
        final double eps = 1E-5;
        return Math.abs(this.x - other.getX()) < eps && Math.abs(this.y - other.getY()) < eps;
    }
}
