package thd.gameobjects.movable;

import thd.game.managers.GamePlayManager;
import thd.game.utilities.GameView;
import thd.gameobjects.base.CollidingGameObject;
import thd.gameobjects.base.MainCharacter;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;


/**
 * this class is for the main object.
 */
public class Pumkinball extends CollidingGameObject implements MainCharacter {
    private final int shotDurationInMilliseconds;
    private final List<CollidingGameObject> collidingGameObjectsForPathDecision;
    private int currentJumpSoundId;
    private long lastJumpSoundTime;
    private static final int JUMP_SOUND_COOLDOWN_MS = 300;
    private static final int MAX_JUMPS = 3;
    private int jumpsRemaining;
    private long lastJumpTime;
    private static final long JUMP_COOLDOWN_MS = 3;

    /**
     * this is for the state of the main charachter.
     */
    public enum State {
        /**
         * we have those 3 states.
         */
        NORMAL, JUMPING, DESTROYED
    }

    /**
     * this variable will be the State variable that let us know in which state is the main character in.
     */
    public State currentState;

    private enum JumpingState {
    }

    private static final double NORMAL_GRAVITY = 0.2;
    private static final double INITIAL_GRAVAVITY = 0.1;
    private static final double FAST_GRAVITY = 0.3;
    private static final double NORMAL_JUMP = -5;
    private double fallspeed;
    private boolean isOnPlatform;
    private double velocityX;
    private static final double AUTO_JUMP_FORCE = -7;
    private double currentGravity;

    /**
     * this is the constructor.
     *
     * @param gameView        is for the display of the object "Main character".
     * @param gamePlayManager for the gameplay interraction.
     */
    public Pumkinball(GameView gameView, GamePlayManager gamePlayManager) {
        super(gameView, gamePlayManager);
        height = 30;
        width = 30;
        position.updateCoordinates(360, 200);
        size = 20;
        rotation = 0.0;
        speedInPixel = 5;
        shotDurationInMilliseconds = 300;
        hitBoxOffsets(0, 0, 0, 0);
        this.collidingGameObjectsForPathDecision = new LinkedList<>();
        currentState = State.NORMAL;
        velocityX = 0;
        isOnPlatform = false;
        fallspeed = 3;
        currentGravity = INITIAL_GRAVAVITY;
        currentJumpSoundId = -1;
        lastJumpSoundTime = -JUMP_SOUND_COOLDOWN_MS;
        resetPosition();
    }

    @Override
    public void reactToCollisionWith(CollidingGameObject other) {
        if ((other instanceof Hand || other instanceof Enemie1 || other instanceof Bat) && currentState != State.DESTROYED) {
            currentState = State.DESTROYED;
            this.clearPathBlockingObjects();
            gamePlayManager.lifeLost();
        } else {
            // More precise platform collision detection
            double pumpkinBottom = position.getY() + height;
            double otherTop = other.getPosition().getY();
            double verticalOverlap = pumpkinBottom - otherTop;

            if (verticalOverlap > 0 && verticalOverlap < 15 && velocityX >= 0) {
                position.updateCoordinates(position.getX(), otherTop - height);
                velocityX = AUTO_JUMP_FORCE;
                currentState = State.JUMPING;
                isOnPlatform = false;
                playJumpSound();
            }
        }
    }

    @Override
    public String toString() {
        return "Pumpkinball: " + position;
    }

    @Override
    public void addToCanvas() {
        gameView.addImageToCanvas("pumpkinball.png", position.getX(), position.getY(), size / 250, rotation);
    }

    /**
     * this methode allows us to clear all blocking objects.
     */
    public void clearPathBlockingObjects() {
        collidingGameObjectsForPathDecision.clear();
    }

    /**
     * this methode removes specific blocking object.
     *
     * @param collidingGameObject the obstacle that we want to remove.
     */
    public void removePathBlockingObject(CollidingGameObject collidingGameObject) {
        collidingGameObjectsForPathDecision.remove(collidingGameObject);
    }

    /**
     * this Methode moves the object up.
     */
    public void up() {
        long currentTime = gameView.gameTimeInMilliseconds();

        // Check if we can jump (has jumps remaining and cooldown has passed)
        if ((isOnPlatform || jumpsRemaining > 0) && currentState != State.DESTROYED && (currentTime - lastJumpTime >= JUMP_COOLDOWN_MS)) {
            // Reset jumps if on platform
            if (isOnPlatform) {
                jumpsRemaining = MAX_JUMPS;
            }
            if (jumpsRemaining > 0) {
                velocityX = NORMAL_JUMP;
                currentState = State.JUMPING;
                isOnPlatform = false;
                jumpsRemaining--;
                lastJumpTime = currentTime;
                playJumpSound();
            }
        } else if (currentState == State.JUMPING && velocityX > AUTO_JUMP_FORCE) {
            // Allow slight mid-air control
            velocityX = Math.max(NORMAL_JUMP * 0.7, velocityX - 1.5);
        }
    }

    /**
     * this methode moves the object down.
     */
    public void down() {
        if (currentState == State.NORMAL) {
            position.down(speedInPixel);
            isOnPlatform = false;
            for (CollidingGameObject collidingGameObject : collidingGameObjectsForPathDecision) {
                if (collidesWith(collidingGameObject)) {
                    position.up(speedInPixel);
                    break;
                }
            }
        }
    }

    /**
     * this methode moves the object left.
     */
    public void left() {
        position.left(speedInPixel);
        for (CollidingGameObject collidingGameObject : collidingGameObjectsForPathDecision) {
            if (collidesWith(collidingGameObject)) {
                position.right(speedInPixel); // Bewegung im Fall einer Kollision wieder zurücknehmen!
                break;
            }
        }
    }

    /**
     * this methode moves the object right.
     */
    public void right() {
        if (position.getX() + width < gameView.WIDTH) { // Check if the ball is not at the right edge
            position.right(speedInPixel);
            for (CollidingGameObject collidingGameObject : collidingGameObjectsForPathDecision) {
                if (collidesWith(collidingGameObject)) {
                    position.left(speedInPixel); // Move back if collision occurs
                    break;
                }
            }
        }
    }

    /**
     * this method lets the character shoots.
     */
    @Override
    public void shoot() {
        if (gameView.gameTimeInMilliseconds() > shotDurationInMilliseconds) {
            if (gameView.timer(300, 0, this)) {
                gamePlayManager.spawnGameObject(new Shot(gameView, gamePlayManager, position.getX(), position.getY()));
            }
        }
    }

    @Override
    public void updateStatus() {
        switch (currentState) {
            case NORMAL:
                if (!isOnPlatform) {
                    velocityX = Math.min(velocityX + currentGravity, fallspeed);
                    position.down(velocityX);
                    currentState = State.JUMPING;
                } else {
                    velocityX = 0;
                    jumpsRemaining = MAX_JUMPS; // Reset jumps when on platform
                }
                break;
            case JUMPING:
                velocityX = Math.min(velocityX + currentGravity, fallspeed);
                position.down(velocityX);
                if (position.getY() > gameView.HEIGHT) {
                    gamePlayManager.lifeLost();
                    resetPosition();
                }
                break;
            case DESTROYED:
                resetPosition();
                currentState = State.NORMAL;
                break;
        }
        isOnPlatform = false;
    }

    private void playJumpSound() {
        long currentTime = gameView.gameTimeInMilliseconds();
        if (currentTime - lastJumpSoundTime >= JUMP_SOUND_COOLDOWN_MS) {
            if (currentJumpSoundId != -1) {
                gameView.stopSound(currentJumpSoundId);
            }
            currentJumpSoundId = gameView.playSound("jumping.wav", false);
            lastJumpSoundTime = currentTime;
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
        if (!super.equals(obj)) {
            return false;
        }
        Pumkinball other = (Pumkinball) obj;
        return shotDurationInMilliseconds == other.shotDurationInMilliseconds && Objects.equals(collidingGameObjectsForPathDecision, other.collidingGameObjectsForPathDecision);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), shotDurationInMilliseconds, collidingGameObjectsForPathDecision);
    }

    /**
     * this methode is for resetting the position of the character each time it looses a live or a level is completed.
     */
    public void resetPosition() {
        position.updateCoordinates(360, 200);
        velocityX = 0;
        isOnPlatform = false;
        currentState = State.NORMAL;
        jumpsRemaining = MAX_JUMPS; // Reset jumps
    }
    /**
     * this methode lets us choose what will change between the easy and hard state.
     *
     * @param difficultylevel this for the level number.
     */
    public void changeDifficulty(int difficultylevel) {
        if (difficultylevel < 3) {
            currentGravity = INITIAL_GRAVAVITY;
            fallspeed = 3;
        } else if (difficultylevel < 6) {
            currentGravity = NORMAL_GRAVITY;
            fallspeed = 4;
        } else {
            currentGravity = FAST_GRAVITY;
            fallspeed = 5;
        }
    }
}