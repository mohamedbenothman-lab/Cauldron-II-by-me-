package thd.game.utilities;

import thd.game.level.Difficulty;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * this class is made for the data access.
 */

public class FileAccess {
    private static final Path SAVEGAME_DIRECTORY = Paths.get(System.getProperty("user.home")).resolve("game");
    private static final String SAVEGAME_FILENAME = "mohamed_ben-othman_game.txt";
    private static final Path SAVEGAME_FILE = SAVEGAME_DIRECTORY.resolve(SAVEGAME_FILENAME);

    /**
     * this methode writes the diff to the disc.
     *
     * @param difficulty is the dificulty of the game easy hard or standard.
     */
    public static void writeDifficultyToDisc(Difficulty difficulty) {
        try {
            // 🔧 Explicitly check if the directory exists
            if (!Files.exists(SAVEGAME_DIRECTORY)) {
                Files.createDirectories(SAVEGAME_DIRECTORY);
            }

            Files.writeString(SAVEGAME_FILE, difficulty.name());
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * this reads the difficulty from the disc.
     *
     * @return this will return us the difficulty written in the disc.
     */

    public static Difficulty readDifficultyFromDisc() {
        try {
            String content = Files.readString(SAVEGAME_FILE).trim();
            for (Difficulty d : Difficulty.values()) {
                if (d.name().equals(content)) {
                    return d;
                }
            }
            return Difficulty.STANDARD;
        } catch (IOException e) {
            return Difficulty.STANDARD;
        }
    }
}
