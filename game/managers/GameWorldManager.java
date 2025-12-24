package thd.game.managers;
import thd.game.utilities.GameView;
import thd.gameobjects.base.GameObject;
import thd.gameobjects.base.Position;
import thd.gameobjects.movable.*;
import thd.gameobjects.unmovable.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

class GameWorldManager extends GamePlayManager{
    final List<GameObject> gameObjects;
    private final List<GameObject> activatableGameObjects;
    private final List<GameObject> deactivatableGameObjects;
    private WitchRight witchRight;
    private WitchLeft witchLeft;
    private HashMap<String, List<Position>> movementPatterns;

    /**
     * this is the constructor.
     *
     * @param gameView for the display of our game.
     */
    GameWorldManager(GameView gameView) {
        super(gameView);
        overlay = new Overlay(gameView, this);
        gameObjects = new ArrayList<GameObject>();
        activatableGameObjects = new ArrayList<>();
        deactivatableGameObjects = new ArrayList<>();
        witchRight = new WitchRight(gameView, this);
        witchLeft = new WitchLeft(gameView, this);
        this.pumkinball = createPumkinball();
        pumkinball.getPosition().updateCoordinates(360, 200);
    }
    private Pumkinball createPumkinball() {
        Pumkinball pumkinball = new Pumkinball(gameView, this);
        pumkinball.resetPosition();
        pumkinball.currentState = Pumkinball.State.NORMAL;
        return pumkinball;
    }
    protected void initializeLevel() {
        activatableGameObjects.clear();
        destroyAllGameObjects();

        spawnGameObject(overlay);

        spawnGameObject(witchLeft);
        spawnGameObject(witchRight);
        spawnGameObject(pumkinball);
        activatableGameObjects.clear();
        spawnGameObjects();
        spawnGameObjectsFromWorldString();
        clearListsForPathDecisionsInGameObjects();
    }
    private void clearListsForPathDecisionsInGameObjects() {
        for (GameObject gameObject : gameObjects) {
            if (gameObject instanceof Pumkinball){
                ((Pumkinball) gameObject).clearPathBlockingObjects();
            }
        }
    }
    private void spawnGameObjects() {
        Hand hand = new Hand(gameView, this);
        gameObjects.add(hand);

    }
    private void spawnGameObjectsFromWorldString() {
        ArrayList<String> rows = new ArrayList<>(Arrays.asList(level.world.split("\n")));
        int tileSize = 80; // 80px per tile

        for (int row = 0; row < rows.size(); row++) {
            String currentRow = rows.get(row);
            for (int col = 0; col < currentRow.length(); col++) {
                char c = currentRow.charAt(col);
                int x = col * tileSize; // Convert column to X-coordinate
                int y = row * tileSize; // Convert row to Y-coordinate

                switch (c) {
                    case 'P':
                        spawnGameObject(new Platform(gameView, x, y, this));
                        break;
                    case 'E':
                        ActivatablePlatform platform = new ActivatablePlatform(gameView, this, x, y);
                        spawnGameObject(platform);
                        addActivatableGameObject(platform);
                        break;
                    case 'B':
                        spawnGameObject(new Bat(gameView, this, x, y));
                        break;
                    case 'X':
                        Block block = new Block(gameView, this);
                        spawnGameObject(block);
                        break;
                    case 'H':
                        Hand hand = new Hand(gameView, this);
                        spawnGameObject(hand);
                        break;
                    case 'M':
                        Enemie1 enemie1 = new Enemie1(gameView, this);
                        spawnGameObject(enemie1);
                        break;
                    case 'I':
                        spawnGameObject(new Boss(gameView, this));
                        break;
                }
            }
        }
    }

    private void addActivatableGameObject(GameObject gameObject) {
        if (gameObject instanceof ActivatablePlatform) {
            activatableGameObjects.add(gameObject);
        }
    }
}
