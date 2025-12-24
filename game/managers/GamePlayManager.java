package thd.game.managers;

import thd.game.utilities.GameView;
import thd.gameobjects.base.CollidingGameObject;
import thd.gameobjects.base.GameObject;
import thd.gameobjects.movable.Pumkinball;
import thd.gameobjects.unmovable.Overlay;

import java.util.*;

/**
 * This class is for the management of the gameplay.
 */
public class GamePlayManager extends WorldShiftManager {
    private final GameObjectManager gameObjectManager;
    private final List<CollidingGameObject> objectsToDestroy;
    protected static final int LIVES = 3;
    protected int lives;
    protected int points;
    private Map<String, Integer> playerScores;

    /**
     * this is the constructor.
     *
     * @param gameView for the display of our game.
     */

    GamePlayManager(GameView gameView) {
        super(Objects.requireNonNull(gameView, "GameView is null"));
        this.gameObjectManager = new GameObjectManager();
        playerScores = new HashMap<>();
        playerScores.put("player1", 0);
        playerScores.put("player2", 0);
        this.gameView = gameView;
        lives = LIVES;
        points = 0;
        objectsToDestroy = new ArrayList<>();
    }

    /**
     * this method adds the game object declared.
     *
     * @param gameObject the gameobject that we want to add.
     */
    public void spawnGameObject(GameObject gameObject) {
        gameObjectManager.add(gameObject);
        if (gameObject instanceof Pumkinball) {
            this.pumkinball = (Pumkinball) gameObject;
        }
    }
    /**
     * this methode is for removing the gameobject declared.
     *
     * @param gameObject the gameobject thet we want to delete it.
     */
    public void destroyGameObject(CollidingGameObject gameObject) {
        objectsToDestroy.add(gameObject);
    }

    /**
     * this method removes all refrences to a destroyed object.
     *
     * @param gameObject the object that we want to clean its parameters.
     */
    private void cleanUpReferencesTo(CollidingGameObject gameObject) {
        for (GameObject obj : gameObjectManager.getGameObjects()) {
            if (obj instanceof Pumkinball) {
                ((Pumkinball) obj).removePathBlockingObject(gameObject);
            }
        }
    }
    private void processDestruction() {
        for (CollidingGameObject gameObject : objectsToDestroy) {
            gameObjectManager.remove(gameObject);
            gameObjectManager.removeFromCollisionManagement(gameObject);
            if (gameObject instanceof Pumkinball) {
                ((Pumkinball) gameObject).clearPathBlockingObjects();
            }
            cleanUpReferencesTo(gameObject);
        }
        objectsToDestroy.clear();
    }

    /**
     * this methode deletes or removes all the objects in the game.
     */
    public void destroyAllGameObjects() {
        for (GameObject obj : gameObjectManager.getGameObjects()) {
            if (obj instanceof Pumkinball) {
                ((Pumkinball) obj).clearPathBlockingObjects();
            }
        }
        gameObjectManager.removeAll();

    }

    @Override
    protected void gameLoop() {
        processDestruction();
        super.gameLoop();
        gameObjectManager.gameLoop();
        gamePlayManagement();
    }

    /**
     * this mehtode creates the objects square and our bats.
     */
    private void gamePlayManagement() {
    }

    /**
     * this methode is when the player looses a life.
     */
    public void lifeLost() {
        lives--;
        updateHUD();
        if (lives <= 0) {
            gameOver();
        }
    }

    /**
     * this method adds point when we kill an enemy.
     *
     * @param amount this is the points that we will add after killing an enemy.
     */
    public void addPoints(int amount) {
        points += amount;
        updateHUD();
    }

    /**
     * this methode is for updating the games score and lives.
     */
    private void updateHUD() {
        gameView.updateStatusText("Lives: " + lives + "| Score: " + points);
    }

    /**
     * this methode ends the game when the lives reaches 0.
     */
    protected void gameOver() {
        // Destroy all objects EXCEPT the overlay
        for (GameObject obj : gameObjectManager.getGameObjects()) {
            if (!(obj instanceof Overlay)) {
                if (obj instanceof Pumkinball) {
                    ((Pumkinball) obj).clearPathBlockingObjects();
                }
                gameObjectManager.remove(obj);
            }
        }

        // Immediately set game state to GAME_OVER without delay
        if (this instanceof GameManager) {
            ((GameManager) this).updateGameState(GameState.GAME_OVER);
            gameView.stopAllSounds();
            gameView.playSound("gameover.wav", false);
        }
    }
}
