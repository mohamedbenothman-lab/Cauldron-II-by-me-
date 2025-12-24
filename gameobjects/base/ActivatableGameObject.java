package thd.gameobjects.base;
/**
 * this is an Interface class.
 */
public interface ActivatableGameObject {
    /**
     * this methode is for the activation of the object.
     */
    void activate();

    /**
     * this disactivates the object.
     */
    void deactivate();

    /**
     * this will see if the object is active or not.
     *
     * @return it returns a boolean value.
     */
    boolean isActivated();
}
