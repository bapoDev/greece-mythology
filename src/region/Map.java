package region;

import assets.Biomes;

import java.util.concurrent.Callable;

public class Map {

    public static int size;
    public Tile[][] map;
    // public Building[][] buildingMap;
    
    public Map (int size)
    {
        this.size = size;
    }

    public void generate () throws Exception
    {
        processMapOperation(generateBase);
    }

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
}
