import util.StringStyling;

public class Tile {
    private Biome biome;
    // private Island island;
    
    public Tile(Biome biome)
    {
        this.biome = biome;
        // this.island = island;
    }

    public String toString()
    {
        return stringify(" ", biome.color.bg);
    }
}
