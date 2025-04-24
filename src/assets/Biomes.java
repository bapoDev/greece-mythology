package assets;

import utils.Color;

/**
 * enum for the Biomes
 */
public enum Biomes {
    // the ocean
    OCEAN(Color.BLUE, null),
    // the plains
    PLAIN(Color.GREEN, Resource.SHEEP),
    // the mountains
    MOUNTAIN(Color.WHITE, Resource.ORES),
    // the crops
    CROP(Color.YELLOW, Resource.WHEAT),
    // the forests
    FOREST(Color.MAGENTA, Resource.WOOD);

    // the color to be displayed in game
    public final Color color;
    // the resource they produce
    public final Resource resource;

    /**
     * constructor for Biomes enum
     * @param color the color of the Biome
     * @param resource the resource to produce
     */
    Biomes(Color color, Resource resource)
    {
        this.color = color;
        this.resource = resource;
    }
}
