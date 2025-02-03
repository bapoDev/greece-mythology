import util.Color;

public enum Biome{
    OCEAN(Color.BLUE),
    PLAIN(Color.GREEN),
    MOUNTAIN(Color.WHITE),
    CROP(Color.YELLOW),
    FOREST(Color.MAGENTA)

    public Color color;

    public Biome(Color color)
    {
        this.color = color;
    }
}
