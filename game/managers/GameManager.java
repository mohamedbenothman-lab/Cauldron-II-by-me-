package thd.game.managers;

import thd.game.level.Difficulty;
import thd.game.level.Level;
import thd.game.utilities.FileAccess;
import thd.game.utilities.GameView;
import thd.screens.GameInfo;
import thd.screens.Screens;

import static thd.screens.GameInfo.GAME_OVER_MESSAGE;
import static thd.screens.GameInfo.VICTORY_MESSAGE;

/**
 * Manages core gameplay elements: bat and platforms.
 */
class GameManager extends LevelManager {
    private GameState gameState;
    private long stateEndTime;
    private boolean pendingRestart;

    /**
     * Creates a new GameManager with the specified GameView.
     *
     * @param gameView The GameView instance to associate with this manager
     */
    GameManager(GameView gameView) {
        super(gameView);
        startNewGame();
    }

    @Override
    protected void initializeGame() {
        super.initializeGame();
        lives = LIVES; // Reset lives safely on new game start
        points = 0;    // Reset score
        destroyAllGameObjects(); // Clear pending destructions to avoid leftover logic
        initializeLevel();
    }

    @Override
    protected void gameLoop() {
        if (pendingRestart) {
            gameObjects.clear();
            pendingRestart = false;
            startNewGame();
            return;
        }
        super.gameLoop();
        gameManagement();
    }

    @Override
    protected void initializeLevel() {
        super.initializeLevel();
        overlay.showMessage(level.name, 2);
        gameState = GameState.IN_GAME;
    }

    /**
     * Handles game state transitions such as end of level, game over, or victory.
     */
    private void gameManagement() {
        if (endOfGame()) {
            if (gameState != GameState.GAME_OVER) {
                gameOver();
                stateEndTime = System.currentTimeMillis() + 2000;
            } else if (System.currentTimeMillis() > stateEndTime) {
                Screens.showEndScreen(gameView, GAME_OVER_MESSAGE + points);
                restartAfterDeath();
                return;
            }
        } else if (endOfLevel()) {
            completeCurrentLevel();
        }

        if (!overlay.isMessageShown()) {
            switch (gameState) {
                case LEVEL_COMPLETE:
                    if (System.currentTimeMillis() > stateEndTime) {
                        if (hasNextLevel()) {
                            overlay.stopShowing();
                            switchToNextLevel();
                            gameState = GameState.IN_GAME;
                            resetPlayerPosition();
                        } else {
                            Screens.showEndScreen(gameView, "VICTORY!\nAll levels completed!\nPoints: " + points);
                            victory();
                        }
                    }
                    break;
                case GAME_OVER:
                    if (System.currentTimeMillis() > stateEndTime) {
                        Screens.showEndScreen(gameView, "GAME OVER\nPoints: " + points);
                        restartAfterDeath();
                    }
                    gameView.stopAllSounds();
                    gameView.playSound("gameover.wav", false);
                    break;
                case VICTORY:
                    if (System.currentTimeMillis() > stateEndTime) {
                        Screens.showEndScreen(gameView, VICTORY_MESSAGE + points);
                        startNewGame();
                    }
                    break;
            }
        }
    }

    /**
     * Starts a new game after showing the start screen and selecting difficulty.
     */
    private void startNewGame() {
        Level.difficulty = FileAccess.readDifficultyFromDisc();
        String selection = Screens.showStartScreen(gameView, GameInfo.TITLE, GameInfo.DESCRIPTION, Level.difficulty.name);
        Level.difficulty = Difficulty.fromName(selection);
        FileAccess.writeDifficultyToDisc(Level.difficulty);
        initializeGame();
    }

    /**
     * Triggers a restart flag to reset the game safely after the loop iteration.
     */
    private void restartAfterDeath() {
        pendingRestart = true;
    }

    /**
     * Resets player position to the starting location.
     */
    private void resetPlayerPosition() {
        if (pumkinball != null) {
            pumkinball.resetPosition();
        }
    }

    /**
     * Checks if the player has reached the end of the level.
     *
     * @return true if player reached end of level
     */
    private boolean endOfLevel() {
        return pumkinball != null && pumkinball.getPosition().getX() >= gameView.WIDTH - pumkinball.getWidth()
                && gameState == GameState.IN_GAME;
    }

    /**
     * Checks if the player has no lives left.
     *
     * @return true if game over condition is met
     */
    private boolean endOfGame() {
        return lives <= 0;
    }

    /**
     * Handles level completion logic.
     */
    private void completeCurrentLevel() {
        if (gameState != GameState.LEVEL_COMPLETE) {
            updateGameState(GameState.LEVEL_COMPLETE);
            overlay.showMessage(GameInfo.LEVEL_COMPLETE, 2);
        }
    }

    /**
     * Handles victory logic by safely restarting after loop.
     */
    private void victory() {
        updateGameState(GameState.VICTORY);
    }

    @Override
    protected void gameOver() {
        super.gameOver();
        if (gameState != GameState.VICTORY) {
            updateGameState(GameState.GAME_OVER);
        }
    }

    /**
     * Updates the current game state with end time.
     *
     * @param newState New game state to set
     */
    void updateGameState(GameState newState) {
        this.gameState = newState;
    }
}