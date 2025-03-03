package region;

import assets.Biomes;
import region.building.Building;
import region.building.Port;

import java.util.Random;

public class Map {

    private final Random rand;
    public int size;
    public Tile[][] map;
    public Building[][] buildingMap;

    /**
     * constructor for Map
     * 
     * @param size the size of the map, it is a square
     */
    public Map(int size) {
        this.rand = new Random();
        this.size = size;
        this.buildingMap = new Building[size][size];
    }

    /**
     * generates the map, only called once per game
     */
    public void generate() {
        int waterTiles = 0;
        int totalTiles = size * size;
        int minWaterTiles = (int) (totalTiles * 2 / 3.0);
        int attempts = 0;
        int maxAttempts = 100;

        this.map = new Tile[size][size];

        // filling with water
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                this.map[i][j] = new Tile(Biomes.OCEAN);
                waterTiles++;
            }
        }

        while (waterTiles > minWaterTiles && attempts < maxAttempts) {
            int islandSize = rand.nextInt(3) + 2;
            int startX = rand.nextInt(size);
            int startY = rand.nextInt(size);

            if (startX + islandSize < size && startY + islandSize < size) {
                boolean canPlaceIsland = true;
                for (int i = startX; i < startX + islandSize; i++) {
                    for (int j = startY; j < startY + islandSize; j++) {
                        if ((i > 0 && map[i - 1][j].getBiome() != Biomes.OCEAN) ||
                                (i < size - 1 && map[i + 1][j].getBiome() != Biomes.OCEAN) ||
                                (j > 0 && map[i][j - 1].getBiome() != Biomes.OCEAN) ||
                                (j < size - 1 && map[i][j + 1].getBiome() != Biomes.OCEAN)) {
                            canPlaceIsland = false;
                            break;
                        }
                    }
                    if (!canPlaceIsland)
                        break;
                }

                if (canPlaceIsland) {
                    for (int i = startX; i < startX + islandSize; i++) {
                        for (int j = startY; j < startY + islandSize; j++) {
                            Biomes randomBiome = Biomes.values()[rand.nextInt(Biomes.values().length)];
                            map[i][j].setBiome(randomBiome);
                            waterTiles--;
                        }
                    }
                }
            }
            attempts++;
        }
    }

    /**
     * Return if a building can be place in a given tile
     * 
     * @param tile the tile where we want to place the building
     * @return true if a building can be placed on the tile
     **/
    public boolean canPlaceBuilding(Tile tile) {
        return tile.getBiome() == Biomes.OCEAN;
    }

    /**
     * places a given building at a given position
     * 
     * @param building the building to place
     * @param posX     the X position
     * @param posY     the Y position
     */
    public void placeBuilding(Building building, int posX, int posY) {
        if (!canPlaceBuilding(map[posX][posY])) {
            return;
        }

        if (building instanceof Port && isNextToOcean(posX, posY))
            this.buildingMap[posX][posY] = building;
        this.buildingMap[posX][posY] = building;
    }

    /**
     * checks if a given coordinate is next to an ocean
     * 
     * @param x the X position
     * @param y the Y position
     * @return true if there is an Ocean in one or more of the four cardinal points
     */
    private boolean isNextToOcean(int x, int y) {
        int[][] directions = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };
        for (int[] dir : directions) {
            int newX = x + dir[0];
            int newY = y + dir[1];
            if (newX >= 0 && newX < size && newY >= 0 && newY < size) {
                if (map[newX][newY].getBiome() == Biomes.OCEAN) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * prints the map...
     */
    public void printMap() {
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                System.out.print(this.map[i][j]);
            }
            System.out.print('\n');
        }
    }

    /**
     * temporary method before livrable 3
     */
    public void checkProduction() {
        for (Building[] listBuil : buildingMap) {
            for (Building buil : listBuil) {
                if (buil != null)
                    System.out.printf("This %s produces %s%n", buil.getName(), buil.produce());
            }
        }
    }
}
