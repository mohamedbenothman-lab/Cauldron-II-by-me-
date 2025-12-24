package thd.game.bin;

import thd.game.managers.GameViewManager;

/**
 * this is the main class of the game.
 */
public class StartGame {
    /**
     *  Constructor.
     */
    public StartGame() {
    }
    /**
     * this is the main methode.
     *
     * @param args command goal argument.
     */
    public static void main(String[] args) {
        new GameViewManager();
    }
}