package thd.game.managers;

import thd.game.utilities.GameView;

/**
 * Manages the visual representation of the game and starts the game loop.
 */
public class GameViewManager {
    private final GameView gameView;
    private final GameManager gameManager;
    private final GamePlayManager gamePlayManager;

    /**
     * Initializes the game view and objects.
     */
    public GameViewManager() {
        gameView = new GameView();
        gamePlayManager = new GamePlayManager(gameView);
        gameManager = new GameManager(gameView);
        gameView.showStatistic(false);
        gameView.updateStatusText("Mohamed BenOthman - Java Programmierung SS 2025");
        gameView.updateWindowTitle("Cauldron II");
        gameView.updateWindowIcon("icon.png");
        gameManager.initializeGame();
        startGameLoop();
    }

    /**
     * Starts the main game loop, drawing all active game objects.
     */
    private void startGameLoop() {
        while (gameView.isVisible()) {
            gameManager.gameLoop();
            gameView.plotCanvas();
        }
    }
}
