package thd.gameobjects.movable;

import thd.gameobjects.base.MovementPattern;
import thd.gameobjects.base.Position;

class SinusoidalMovementPattern extends MovementPattern {

    private double baseX;
    private double baseY;
    private double angle;
    private boolean movingRight;

    SinusoidalMovementPattern(double x, double y) {
        this.baseX = x;
        this.baseY = y;
        angle = 0;
        movingRight = true;
    }

    /**
     * we need to use the @override to change the Methode to make it compatible with our goal.
     *
     * @return a new Position for the first point of the sinusoidal path
     */
    @Override
    protected Position startPosition() {
        return new Position(baseX, baseY);
    }

    /**
     * we also need to change this methode to let the object make a sinusoidal movement.
     *
     * @return a new position for the next point of the sinusoidal path.
     */
    @Override
    protected Position nextPosition() {
        double waveHeight = 50;
        double waveLength = 2;
        angle += 3;
        double y = baseY + Math.sin(Math.toRadians(angle * waveLength)) * waveHeight;
        double x;
        if (movingRight) {
            x = baseX + angle;
        } else {
            x = baseX - angle;
        }
        if (x >= 1200 || x <= 50) {
            movingRight = !movingRight;
            baseX = x; // Update baseX to current x so next movement is smooth.
            angle = 0;
            if (angle >= 360){
                angle = 0; //for smoother trajectory.
            }
        }

        return new Position(x, y);
    }
}