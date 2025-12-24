package thd.game.managers;
import thd.game.utilities.SortedGameObjectsList;
import thd.gameobjects.base.CollidingGameObject;
import thd.gameobjects.base.GameObject;

import java.util.LinkedList;
import java.util.List;

/**
 * this class manages Objects by removing adding and update them .
 *
 */
class GameObjectManager extends CollisionManager {
    private final List<GameObject> gameObjects;
    private final List<GameObject> gameObjectsToBeAdded;
    private final List<GameObject> gameObjectsToBeRemoved;
    private static final int MAXIMUM_NUMBER_OF_GAME_OBJECTS = 500;

    /**
     * this is the constructor.
     */
    GameObjectManager() {
        gameObjects = new SortedGameObjectsList();
        gameObjectsToBeAdded = new LinkedList<>();
        gameObjectsToBeRemoved = new LinkedList<>();
    }

    /**
     * this method adds the objects and the objects will be added at the begging of the game loop.
     *
     * @param gameObject the object that will be added.
     */
    void add(GameObject gameObject) {
        gameObjectsToBeAdded.add(gameObject);
        addToCollisionManagement(gameObject);
    }
    /**
     * get all active game objects.
     *
     * @return the methode returns a list objects in the game.
     */
    List<GameObject> getGameObjects() {
        return List.copyOf(gameObjects);
    }
    /**
     * remove from collision management.
     */
    @Override
    protected void removeFromCollisionManagement(GameObject gameObject) {
        if (gameObject instanceof CollidingGameObject) {
            super.removeFromCollisionManagement(gameObject);
        }
    }

    /**
     * this methode removes the object from the game.
     *
     * @param gameObject the object that will be removed.
     */
    void remove(GameObject gameObject) {
        gameObjectsToBeRemoved.add(gameObject);

    }

    /**
     * this removes all the objects from the game.
     */
    void removeAll(){
        gameObjectsToBeRemoved.addAll(gameObjects);
    }

    /**
     * updating the game object lise by first removing the objects, then adding new ones.
     */
    private void updateLists(){
        if (gameObjects.size() > MAXIMUM_NUMBER_OF_GAME_OBJECTS) {
            throw new TooManyGameObjectsException("too many gameobjects"+ MAXIMUM_NUMBER_OF_GAME_OBJECTS);
        }
        removeFromGameObjects();
        addToGameObjects();
    }

    /**
     * removes all game objects that scheduled for removal, then cleans (or empty) the list after.     */
    private void removeFromGameObjects(){
        for (GameObject gameObject : gameObjectsToBeRemoved) {
            gameObjects.remove(gameObject);
            removeFromCollisionManagement(gameObject);
        }
        gameObjectsToBeRemoved.clear();
    }

    /**
     * adds the game objects that were scheduled to be added, then cleans the list afterward.
     */
    private void addToGameObjects() {
        gameObjects.addAll(gameObjectsToBeAdded);
        for (GameObject toAdd : gameObjectsToBeAdded) {
            gameObjects.add(toAdd);
            addToCollisionManagement(toAdd);
        }
        gameObjectsToBeAdded.clear();
    }

    /**
     * updates the lists of active game objects.
     * then updates each game status.
     * after that update each objects position.
     * and finally add each one to the canvas.
     */
    void gameLoop(){
        updateLists();
        for (GameObject gameObject : gameObjects) {
            gameObject.updateStatus();
            gameObject.updatePosition();
            gameObject.addToCanvas();
        }
        manageCollisions(false);
    }

}
