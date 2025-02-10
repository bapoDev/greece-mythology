package region;

import assets.Biomes;

import java.util.Random;
import java.util.concurrent.Callable;

public class Map {

    public static int size;
    public Tile[][] map;
    private Random rand;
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
    public void generate () throws Exception
    {
        processMapOperation(generateBase);
        processMapOperation(generateIslands);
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

    Callable<Integer> generateBase = () -> {
        this.map = new Tile[size][size];
        for (int i = 0; i < this.size; i++)
        {
            for (int j = 0; j < this.size; j++)
            {
                map[i][j] = new Tile(Biomes.OCEAN);
            }
        }
        return 0;
    };

    Callable<Integer> generateIslands = () -> {
        for (int i = 0; i < size; ++i)
        {
            for (int j = 0; j < size; ++j)
            {
                if (rand.nextInt(10) < 5)
                {
                    map[i][j].setBiome(Biomes.PLAIN);
                }
            }
        }
        return 0;
    };
}
