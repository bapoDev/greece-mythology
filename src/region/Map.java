import assets.Biome;
import assets.Tile;

public class Map {

    public static int size;
    public Tile[][] map;
    // public Building[][] buildingMap;
    
    public Map(int size)
    {
        this.size = size;
    }

    public void generate()
    {
        map = map[this.size][this.size];
        for (int i = 0; i < this.size; i++)
        {
            for (int j = 0; j < this.size; j++)
            {
                map[i][j] = new Tile(Biome.OCEAN);
            }
        }
    }
}
