package thd.game.utilities;

import thd.gameobjects.base.GameObject;

import java.util.LinkedList;
/**
 * Sorts GameObjects by their Y-position (lower Y = higher in display).
 */
public class SortedGameObjectsList extends LinkedList<GameObject> {
    @Override
    public boolean add(GameObject object) {
        for (int i = 0; i < this.size(); i++) {
            if (object.getPosition().getY() < get(i).getPosition().getY()) {
                super.add(i, object);
                return true;
            }
        }
        return super.add(object);
    }
}
