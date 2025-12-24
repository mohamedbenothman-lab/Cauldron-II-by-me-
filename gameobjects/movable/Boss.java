package thd.gameobjects.movable;

import thd.game.managers.GamePlayManager;
import thd.game.utilities.GameView;
import thd.gameobjects.base.CollidingGameObject;
import thd.gameobjects.base.Position;

import java.util.Random;

/**
 * Represents a boss enemy in the game with hybrid movement patterns and shooting capabilities.
 * The boss requires multiple hits to defeat and has periodic invincibility frames after being hit.
 */
public class Boss extends CollidingGameObject {
    /** The interval (in milliseconds) between movement pattern switches. */
    private static final long MOVEMENT_SWITCH_INTERVAL = 3000;
    /** The cooldown period (in milliseconds) between boss shots. */
    private static final long SHOT_COOLDOWN_MS = 700;
    /** The maximum health points of the boss. */
    private static final int MAX_HEALTH = 10;
    /** The duration (in milliseconds) of invincibility after being hit. */
    private static final long INVINCIBILITY_DURATION = 200;

    /** The linear movement pattern used by the boss. */
    private final LinearMovementPattern linearPattern;
    /** The sinusoidal movement pattern used by the boss. */
    private final SinusoidalMovementPattern sinusoidalPattern;
    /** Timestamp of the last movement pattern switch. */
    private long lastMovementSwitchTime;
    /** Timestamp of the last shot fired. */
    private long lastShotTime;
    /** The image file used to represent the boss. */
    private final String currentImage;
    /** Random number generator for movement decisions. */
    private final Random random;
    /** Flag indicating whether linear movement is currently being used. */
    private boolean useLinearMovement;
    /** The current health points of the boss. */
    private int health;
    /** Timestamp of the last hit received. */
    private long lastHitTime;

    /**
     * Creates a new Boss instance.
     *
     * @param gameView The GameView instance for rendering
     * @param gamePlayManager The GamePlayManager for game logic coordination
     */
    public Boss(GameView gameView, GamePlayManager gamePlayManager) {
        super(gameView, gamePlayManager);
        random = new Random();
        width = 80;
        height = 80;
        size = 50;
        speedInPixel = 3.5;
        health = MAX_HEALTH;

        linearPattern = new LinearMovementPattern(900, 300);
        sinusoidalPattern = new SinusoidalMovementPattern(900, 400);

        position.updateCoordinates(linearPattern.startPosition());
        currentImage = "boss.png";
        gameView.playSound("boss_theme.wav", true);
        hitBoxOffsets(10, 10, 10, 10);
        lastMovementSwitchTime = System.currentTimeMillis();
        lastShotTime = System.currentTimeMillis();
        lastHitTime = -INVINCIBILITY_DURATION;
        useLinearMovement = true;
    }

    /**
     * Updates the boss's position based on its current movement pattern.
     * Also handles shooting cooldown and firing logic.
     */
    @Override
    public void updatePosition() {
        // Switch movement pattern if cooldown has elapsed
        if (System.currentTimeMillis() - lastMovementSwitchTime > MOVEMENT_SWITCH_INTERVAL) {
            useLinearMovement = random.nextBoolean();
            lastMovementSwitchTime = System.currentTimeMillis();
        }

        // Move toward current target position based on active movement pattern
        Position target = useLinearMovement
                ? linearPattern.nextPosition()
                : sinusoidalPattern.nextPosition();
        position.moveToPosition(target, speedInPixel);

        // Fire shot if cooldown has elapsed
        if (System.currentTimeMillis() - lastShotTime > SHOT_COOLDOWN_MS) {
            shoot();
            lastShotTime = System.currentTimeMillis();
        }
    }

    /**
     * Creates and spawns a new BossShot projectile.
     */
    private void shoot() {
        gamePlayManager.spawnGameObject(new BossShot(gameView, gamePlayManager,
                position.getX(), position.getY() + height / 2));
    }

    /**
     * Handles collision with other game objects.
     *
     * @param other The CollidingGameObject that collided with this boss
     */
    @Override
    public void reactToCollisionWith(CollidingGameObject other) {
        // Only process hits if not in invincibility period
        if (other instanceof Shot && System.currentTimeMillis() - lastHitTime > INVINCIBILITY_DURATION) {
            health--;
            lastHitTime = System.currentTimeMillis();
            gamePlayManager.destroyGameObject(other);

            // Check if boss has been defeated
            if (health <= 0) {
                gamePlayManager.addPoints(500);
                gamePlayManager.destroyGameObject(this);
            }
        }
    }

    /**
     * Renders the boss on the game canvas.
     * Implements blinking effect during invincibility frames.
     */
    @Override
    public void addToCanvas() {
        // Only render if not in invincibility period or during visible blink phase
        if (System.currentTimeMillis() - lastHitTime > INVINCIBILITY_DURATION || (System.currentTimeMillis() / 100) % 2 == 0) {
            gameView.addImageToCanvas(currentImage, position.getX(), position.getY(), size / 100, rotation);
        }
    }
}