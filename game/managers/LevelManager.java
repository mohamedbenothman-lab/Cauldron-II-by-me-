package thd.game.managers;

import thd.game.level.*;
import thd.game.utilities.GameView;

import java.awt.*;
import java.util.List;

class LevelManager extends GameWorldManager {
    private List<Level> levels;
    private int currentLevel;
    protected LevelManager(GameView gameView) {
        super(gameView);
        initializeGame();
    }
    protected void initializeGame() {
        levels = List.of(new Level1(), new Level2(), new Level3(), new Level4(), new Level5(), new Level6(), new Level7());
        currentLevel = 0;
        level = levels.get(0);
        points = 0;
    }
    @Override
    protected void initializeLevel(){
        super.initializeLevel();
        initializeGameObjects();
    }
    private void initializeGameObjects() {
        gameView.updateBackgroundColor(Color.black);
        level.initializeLevel(this);
        gameView.updateStatusText("%s - Lives: %d - Score: %d" + level.name);
    }
    protected boolean hasNextLevel(){
        return currentLevel + 1 < levels.size();
    }
    protected void switchToNextLevel() {
        if (hasNextLevel()) {
            currentLevel++;
            level = levels.get(currentLevel);
            if (pumkinball != null) {
                pumkinball.changeDifficulty(currentLevel);
                pumkinball.resetPosition();
            }
            initializeLevel();
        } else {
            if (this instanceof GameManager) {
                ((GameManager) this).updateGameState(GameState.VICTORY);
            }
        }
    }
}
