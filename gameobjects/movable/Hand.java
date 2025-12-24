package thd.gameobjects.movable;

import thd.game.managers.GamePlayManager;
import thd.game.utilities.GameView;
import thd.gameobjects.base.CollidingGameObject;
import thd.gameobjects.base.Position;

import java.util.Objects;


/**
 * this class is for the movable object "bat".
 */
public class Hand extends CollidingGameObject {
    private Position target;
    private final LinearMovementPattern movementPattern;
    private String blockImages;
    private int id;

    private enum State {
        FLYING, ATTACKING, DESTROYED
    }

    private State currentState;

    private enum FlyingState {
        FLYING_1("hand_left.png"),
        FLYING_2("hand_right.png");
        private final String display;

        FlyingState(String display) {
            this.display = display;
        }
    }

    private FlyingState flyingState;
    /**
     * this is the constructor.
     *
     * @param gameView is for the display of the object "bat".
     * @param gamePlayManager for the gameplay interraction.
     */
    public Hand(GameView gameView, GamePlayManager gamePlayManager) {
        super(gameView, gamePlayManager);
        currentState = State.FLYING;
        flyingState = FlyingState.FLYING_1;
        height = 50;
        width = 50;
        movementPattern = new LinearMovementPattern(1000, 420);
        position.updateCoordinates(movementPattern.startPosition());
        target = movementPattern.nextPosition();
        size = 30.0;
        rotation = 0.0;
        speedInPixel = 5.0;
        hitBoxOffsets(0, 0, 0, 0);
        id = gameView.playSound("hand.wav", true);
    }

    @Override
    public void reactToCollisionWith(CollidingGameObject other) {
        if (other instanceof Shot) {
            gamePlayManager.addPoints(10);
            gamePlayManager.destroyGameObject(this);
            gameView.stopSound(id);
        }
    }

    @Override
    public String toString() {
        return "hand: " + position;
    }
    @Override
    public void updatePosition() {
        switch (currentState) {
        case FLYING -> {
            blockImages = flyingState.display;
            if (gameView.timer(500, 0, this)) {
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
        gameView.addImageToCanvas(blockImages, position.getX(), position.getY(), size / 25, rotation);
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
        Hand other = (Hand) obj;
        return Objects.equals(target, other.target) && Objects.equals(movementPattern, other.movementPattern);
    }
    private void switchToNextFlyingState() {
        flyingState = flyingState == FlyingState.FLYING_1
                ? FlyingState.FLYING_2
                : FlyingState.FLYING_1;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), target, movementPattern);
    }
}

