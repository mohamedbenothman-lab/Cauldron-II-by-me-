package thd.gameobjects.movable;

import thd.game.managers.GamePlayManager;
import thd.game.utilities.GameView;
import thd.gameobjects.base.CollidingGameObject;
import thd.gameobjects.base.Position;

import java.util.Objects;

/**
 * this class is for the movable object "bat".
 */
public class Bat extends CollidingGameObject {
    private Position target;
    private final SinusoidalMovementPattern movementPattern;
    private String blockImages;
    /**
     * this is the id for the sound
     */
    private int id;

    private enum State {
        FLYING, ATTACKING, DESTROYED
    }

    private State currentState;

    private enum FlyingState {
        FLYING_1("flying_bat1.png"),
        FLYING_2("flying_bat2.png");
        private final String display;

        FlyingState(String display) {
            this.display = display;
        }
    }

    private FlyingState flyingState;

    /**
     * this is the constructor.
     *
     * @param gameView        is for the display of the object "bat".
     * @param gamePlayManager is for the gameplay interractions.
     * @param x               is for the position of the bats.
     * @param y               is for the position of the bats.
     */
    public Bat(GameView gameView, GamePlayManager gamePlayManager, double x, double y) {
        super(gameView, gamePlayManager);
        currentState = State.FLYING;
        flyingState = FlyingState.FLYING_1;
        height = 50;
        width = 50;
        movementPattern = new SinusoidalMovementPattern(x, y);
        position.updateCoordinates(movementPattern.startPosition());
        target = movementPattern.nextPosition();
        size = 30.0;
        rotation = 0.0;
        speedInPixel = 5.0;
        hitBoxOffsets(0, 0, 0, 0);
        id = gameView.playSound("bat.wav", true);
    }

    @Override
    public String toString() {
        return "Bat: " + position;
    }

    @Override
    public void updatePosition() {
        switch (currentState) {
            case FLYING -> {
                blockImages = flyingState.display;
                if (gameView.timer(300, 0, this)) {
                    switchToNextFlyingState();
                }
            }
            case ATTACKING -> {
                //
            }
            case DESTROYED -> {
            }
        }
        target = movementPattern.nextPosition();
        position.moveToPosition(target, speedInPixel);
    }

    @Override
    public void addToCanvas() {
        this.gameView.addImageToCanvas(blockImages, position.getX(), position.getY(), size / 25.0, rotation);
    }

    @Override
    public void reactToCollisionWith(CollidingGameObject other) {
        if (other instanceof Shot) {
            gamePlayManager.addPoints(10);
            gamePlayManager.destroyGameObject(this);
            this.gameView.stopSound(id);
        }

    }
    private void switchToNextFlyingState() {
        flyingState = flyingState == FlyingState.FLYING_1
                ? FlyingState.FLYING_2
                : FlyingState.FLYING_1;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        if (!super.equals(obj)) {
            return false;
        }
        Bat other = (Bat) obj;
        return Objects.equals(this.target, other.target)
                && Objects.equals(this.movementPattern, other.movementPattern);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), target, movementPattern);
    }
}

