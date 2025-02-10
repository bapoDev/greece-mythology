package assets;

import utils.Color;

public enum Biomes {
    OCEAN(Color.BLUE),
    PLAIN(Color.GREEN),
    MOUNTAIN(Color.WHITE),
    CROP(Color.YELLOW),
    FOREST(Color.MAGENTA);

    public Color color;

    Biomes(Color color)
    {
        this.color = color;
    }
}
