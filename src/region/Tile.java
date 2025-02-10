package region;

import assets.Biomes;
import static utils.StringStyling.stringify;

/**
 * class for Tile
 */
public class Tile {
    private Biomes biome;
    // private Island island;

    /**
     * Constructor for a tile
     * @param biome the biome of the tile
     */
    public Tile(Biomes biome)
    {
        this.biome = biome;
        // this.island = island;
    }

    /**
     * gets the biome
     * @return the biome
     */
    public Biomes getBiome() {
        return biome;
    }

    /**
     * sets the biome
     * @param biome the biome
     */
    public void setBiome(Biomes biome) {
        this.biome = biome;
    }

    /**
     * returns a nicely colored string
     * @return the nicely colored string
     */
    public String toString()
    {
        return stringify(" ", biome.color.bg);
    }
}
