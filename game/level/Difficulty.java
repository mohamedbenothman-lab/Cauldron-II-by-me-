package thd.game.level;

/**
 * this package is for the difficulty levels of the game.
 */
public enum Difficulty {
    /**
     * this is the easy difficulty.
     */
    EASY("Einfach"),
    /**
     * this is the medium.
     */
    STANDARD("Standard"),
    /**
     * and this is the hard.
     */
    END("Beenden");
    /**
     * the name of the difficulty either easy medium or end.
     */
    public final String name;

    /**
     * the constructor.
     *
     * @param name the display name for the difficulty level
     */
    Difficulty(String name) {
        this.name = name;
    }
    /**
     * Maps a display name back to the corresponding Difficulty enum value.
     *
     * @param name the display name to look up.
     * @return the matching difficulty enum value, or EASY as default if not found.
     */
    public static Difficulty fromName(String name) {
        for (Difficulty d : Difficulty.values()) {
            if (d.name.equals(name)) {
                return d;
            }
        }
        return EASY;
    }
}
