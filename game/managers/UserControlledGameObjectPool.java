package thd.game.managers;

import thd.game.level.Level;
import thd.game.utilities.GameView;
import thd.gameobjects.movable.Pumkinball;
import thd.gameobjects.unmovable.Overlay;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * this class is for the movement of the main character.
 */

public class UserControlledGameObjectPool{
    protected GameView gameView;
    protected Pumkinball pumkinball;
    protected Level level;
    protected Overlay overlay;
    private long lastUpKeyPressTime;
    private static final long KEY_PRESS_COOLDOWN = 100;

    UserControlledGameObjectPool(GameView gameView) {
        this.gameView = gameView;
    }
    protected void gameLoop() {
        ArrayList<Integer> pressedKeys = new ArrayList<>(Arrays.asList(gameView.keyCodesOfCurrentlyPressedKeys()));
        for (int keyCode : pressedKeys) {
            processMovementKey(keyCode);
        }
    }

    /**
     * this is a getter methode to get the gameview and implement it in our objects because if we dont do so the game will load too many gameview.
     *
     * @return this will return to us the gameview that we need.
     */
    public Pumkinball getPumkinball() {
        return this.pumkinball;
    }
    private void processMovementKey(int keyCode) {
        long currentTime = System.currentTimeMillis();

        if (keyCode == KeyEvent.VK_A || keyCode == KeyEvent.VK_LEFT) {
            pumkinball.left();
        } else if (keyCode == KeyEvent.VK_D || keyCode == KeyEvent.VK_RIGHT) {
            pumkinball.right();
        } else if (keyCode == KeyEvent.VK_W || keyCode == KeyEvent.VK_UP) {
            if (currentTime - lastUpKeyPressTime >= KEY_PRESS_COOLDOWN) {
                pumkinball.up();
                lastUpKeyPressTime = currentTime;
            }
        } else if (keyCode == KeyEvent.VK_S || keyCode == KeyEvent.VK_DOWN) {
            pumkinball.down();
        } else if (keyCode == KeyEvent.VK_SPACE) {
            pumkinball.shoot();
        }
    }
}