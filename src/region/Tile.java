package region;

import assets.Biomes;
import static util.StringStyling.stringify;

public class Tile {
    private Biomes biome;
    // private Island island;
    
    public Tile(Biomes biome)
    {
        this.biome = biome;
        // this.island = island;
    }

    public String toString()
    {
        return stringify(" ", biome.color.bg);
    }
}
