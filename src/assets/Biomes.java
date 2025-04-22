package assets;

import utils.Color;

public enum Biomes {
    OCEAN(Color.BLUE, null),
    PLAIN(Color.GREEN, Resource.SHEEP),
    MOUNTAIN(Color.WHITE, Resource.ORES),
    CROP(Color.YELLOW, Resource.WHEAT),
    FOREST(Color.MAGENTA, Resource.WOOD);

    public final Color color;
    public final Resource resource;

    /**
     * constructor for Biomes enum
     * @param color the color of the Biome
     */
    Biomes(Color color, Resource resource)
    {
        this.color = color;
        this.resource = resource;
    }
}
