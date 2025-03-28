package assets;

import utils.Color;

public enum Biomes {
    OCEAN(Color.BLUE),
    PLAIN(Color.GREEN),
    MOUNTAIN(Color.WHITE),
    CROP(Color.YELLOW),
    FOREST(Color.MAGENTA);

    public final Color color;

    /**
     * constructor for Biomes enum
     * @param color the color of the Biome
     */
    Biomes(Color color)
    {
        this.color = color;
    }
}
