//La documentation de cette page a été généré par IA, elle doit être changée.

package region;

import extension.Extension;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class Region {
    private final Extension extension;
    private LinkedList<Island> islands;
    private final int sizeX;
    private final int sizeY;

    private Biome[][] biomes;

    public Region(Extension extension, int sizeX, int sizeY) {
        this.extension = extension;
        this.islands = new LinkedList<>();
        this.sizeX = sizeX;
        this.sizeY = sizeY;

        initializeRegion();
    }

    /**
     * Get the max number of islands that can be created.
     *
     * @return The number.
     * */
    private int getMaxLand() {
        return (int) ((sizeX * sizeY) * extension.getRatio());
    }

    /**
     * Get all neighbors of coords.
     *
     * @param coords The coords of {@link Biome}.
     * @return The list of neighbors.
     * */
    private List<int[]> getNeighbors(int[] coords) {
        ArrayList<int[]> neighbors = new ArrayList<>();
        if (coords[1] > 0)
            neighbors.add(new int[]{coords[0], coords[1] - 1});
        if (coords[1] < sizeX - 1)
            neighbors.add(new int[]{coords[0], coords[1] + 1});
        if (coords[0] > 0)
            neighbors.add(new int[]{coords[0] - 1, coords[1]});
        if (coords[0] < sizeY - 1)
            neighbors.add(new int[]{coords[0] + 1, coords[1]});
        return neighbors;
    }

    /**
     * Get all neighbors where this coords can extend its island.
     *
     * @param coords The coords of {@link Biome}.
     * @return The list of neighbors.
     * */
    private List<int[]> getFreeNeighbors(int[] coords) {
        Island myIsland = getBiome(coords).getIsland();
        List<int[]> freeNeighbors = new ArrayList<>();
        for (int[] neighbor : getNeighbors(coords)){
            Biome neighboringBiome = getBiome(neighbor);
            for (int[] subNeighbor : getNeighbors(coords)){
                if (neighboringBiome == null) {
                    Island subNeighboringIsland = getBiome(subNeighbor).getIsland();
                    if (subNeighboringIsland == null || subNeighboringIsland == myIsland)
                        freeNeighbors.add(neighbor);
                }
            }
        }
        return freeNeighbors;
    }

    /**
     * Is this coords surrounded by `null`?
     *
     * @return Yes or no.
     * */
    private boolean isSurroundedByNothing(int[] coords) {
        List<int[]> neighbors = getNeighbors(coords);
        for (int[] neighbor : neighbors){
            Biome neighboringBiome = getBiome(neighbor);
            if (neighboringBiome != null)
                return false;
        }
        return true;
    }

    /**
     * Isn't this coords surrounded only by `null`?
     *
     * @return Yes or no.
     * */
    private boolean atLeastOneNeighborIsNotEmpty(int[] coords) {
        return !isSurroundedByNothing(coords);
    }

    /**
     * Get the biome of this coords x and y.
     *
     * @param x The x's position.
     * @param y The y's position.
     * @return The biome.
     * */
    public Biome getBiome(int x, int y) {
        return biomes[y][x];
    }

    /**
     * Get the biome of this coords x and y.
     *
     * @param coords The x and y's position.
     * @return The biome.
     * */
    public Biome getBiome(int[] coords) {
        return getBiome(coords[0], coords[1]);
    }

    /**
     * Set the biome of this coords x and y.
     *
     * @param x The x's position.
     * @param y The y's position.
     * @param biome The new biome.
     * */
    public void setBiome(int x, int y, Biome biome) {
        biomes[y][x] = biome;
    }

    /**
     * Set the biome of this coords x and y.
     *
     * @param coords The x and y's position.
     * @param biome The new biome.
     * */
    public void setBiome(int[] coords, Biome biome) {
        setBiome(coords[0], coords[1], biome);
    }

    /**
     * Generate the biomes of this region.
     * */
    private void initializeRegion() {
        Random rand = new Random();
        biomes = new Biome[sizeY][sizeX];

        int instanciedTiles = 0;
        int limit = rand.nextInt(1, getMaxLand());

        int[] coords;
        int nbTry = 0;
        boolean neighborhood = false;

        do {
            coords = new int[]{rand.nextInt(sizeX), rand.nextInt(sizeY)};
            nbTry++;
        } while (atLeastOneNeighborIsNotEmpty(coords) && nbTry < 5);

        while (instanciedTiles < limit - 1 && nbTry < 5) {
            setBiome(coords, extension.getRandomBiomeInstance());
            List<int[]> neighbors = getFreeNeighbors(coords);
            instanciedTiles++;
            if (!neighborhood || (instanciedTiles < limit && !neighbors.isEmpty() && rand.nextBoolean())){
                neighborhood = true;
                coords = neighbors.remove(rand.nextInt(neighbors.size()));
            } else {
                neighborhood = false;
                nbTry = 0;

                do {
                    coords = new int[]{rand.nextInt(sizeX), rand.nextInt(sizeY)};
                    nbTry++;
                } while (atLeastOneNeighborIsNotEmpty(coords) && nbTry < 5);
            }
        }

        for (int y = 0; y < sizeY; y++){
            for (int x = 0; x < sizeX; x++){
                if (getBiome(x, y) == null)
                    setBiome(x, y, new Sea());
            }
        }
    }

    /**
     * Prints the region map in the terminal.
     * */
    public void printRegion() {
        StringBuilder string = new StringBuilder("+" + "---+".repeat(sizeX) + "\n");

        for (Biome[] line : biomes){
            string.append("|");
            for (Biome tile : line){
                string.append(" ").append(tile.toString()).append(" |");
            }
            string.append("\n+").append("---+".repeat(sizeX)).append("\n");
        }

        System.out.println(string);
    }
}
