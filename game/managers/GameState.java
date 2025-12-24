package thd.game.managers;
/**
 * this package is for the states of the game.
 */
public enum GameState {
    /**
     * this is the standard state.
     */
    IN_GAME,
    /**
     * this state is when we complete a level.
     */
    LEVEL_COMPLETE,
    /**
     * this is the game over is when the main charachter have no more lives.
     */
    GAME_OVER,
    /**
     * this state is when completing all the levels.
     */
    VICTORY
}
