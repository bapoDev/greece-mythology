package region;

import assets.Biomes;
import java.util.Random;
import java.util.concurrent.Callable;

public class Map {

    private Random rand;
    public int size;
    public Tile[][] map;
    // public Building[][] buildingMap;

    /**
     * constructor for Map
     * @param size the size of the map, it is a square
     */
    public Map (int size)
    {
        this.rand = new Random();
        this.size = size;
    }

    /**
     * generates the map, only called once per game
     * @throws Exception
     */
    public void generate()
    {
        int waterTiles = 0;
        int totalTiles = size * size;
        int minWaterTiles = (int) (totalTiles * 2 / 3.0);

        this.map = new Tile[size][size];

        // filling with water
        for (int i = 0; i < this.size; i++) 
        {
            for (int j = 0; j < this.size; j++) 
            {
                map[i][j] = new Tile(Biomes.OCEAN);
                waterTiles++;
            }
        }

        while (waterTiles > minWaterTiles) 
        {
            int islandSize = rand.nextInt(3) + 2;
            int startX = rand.nextInt(size);
            int startY = rand.nextInt(size);

            if (startX + islandSize < size && startY + islandSize < size) 
            {
                boolean canPlaceIsland = true;
                for (int i = startX; i < startX + islandSize; i++) 
                {
                    for (int j = startY; j < startY + islandSize; j++) 
                    {
                        if ((i > 0 && map[i - 1][j].getBiome() != Biomes.OCEAN) ||
                        (i < size - 1 && map[i + 1][j].getBiome() != Biomes.OCEAN) ||
                        (j > 0 && map[i][j - 1].getBiome() != Biomes.OCEAN) ||
                        (j < size - 1 && map[i][j + 1].getBiome() != Biomes.OCEAN)) {
                        canPlaceIsland = false;
                        break;
                    }
                    }
                    if (!canPlaceIsland) break;
                }

                if (canPlaceIsland) 
                {
                    for (int i = startX; i < startX + islandSize; i++) 
                    {
                        for (int j = startY; j < startY + islandSize; j++) 
                        {
                            Biomes randomBiome = Biomes.values()[rand.nextInt(Biomes.values().length)];
                            map[i][j].setBiome(randomBiome);
                            waterTiles--;
                        }
                    }
                }
            }
        }
    }

    /**
     * used to
     * @param task
     * @throws Exception
     */
    public void processMapOperation (Callable<Integer> task) throws Exception
    {
        task.call();
    }

    public void printMap ()
    {
        for (int i = 0; i < this.size; i++)
        {
            for (int j = 0; j < this.size; j++) 
            {
                System.out.print(this.map[i][j]);
            }
            System.out.print('\n');
        }
    }
}
