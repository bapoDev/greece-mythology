package region;

import assets.Biomes;
import region.building.*;

import java.util.Random;

import static utils.StringStyling.stringify;

/**
 * class for Map
 */
public class Map {

	// the random object
	private final Random rand;
	// the length of the map
	public int length;
	// the width of the map
	public int width;
	// the map itself
	public Tile[][] map;
	// the island map
	public int[][] islandMap;
	// the IslandDetector object
	IslandDetector id;

	/**
	 * constructor for Map
	 *
	 * @param length the length of the map
	 * @param width  the width of the map
	 */
	public Map(int length, int width) {
		this.rand = new Random();
		this.length = length;
		this.width = width;
		this.id = new IslandDetector(this);
	}

	/**
	 * generates the map, only called once per game
	 */
	public void generate() {
		int waterTiles = 0;
		int totalTiles = this.length * this.width;
		int minWaterTiles = (int) (totalTiles * 2 / 3.0);
		int attempts = 0;
		int maxAttempts = 100;

		this.map = new Tile[length][width];

		// filling with water
		for (int i = 0; i < this.length; i++) {
			for (int j = 0; j < this.width; j++) {
				this.map[i][j] = new Tile(Biomes.OCEAN, i, j);
				waterTiles++;
			}
		}

		while (waterTiles > minWaterTiles && attempts < maxAttempts) {
			int islandSize = rand.nextInt(3) + 2;
			int startX = rand.nextInt(length);
			int startY = rand.nextInt(width);

			if (startX + islandSize < length && startY + islandSize < width) {
				boolean canPlaceIsland = true;
				for (int i = startX; i < startX + islandSize; i++) {
					for (int j = startY; j < startY + islandSize; j++) {
						if ((i > 0 && map[i - 1][j].getBiome() != Biomes.OCEAN) ||
								(i < length - 1 && map[i + 1][j].getBiome() != Biomes.OCEAN) ||
								(j > 0 && map[i][j - 1].getBiome() != Biomes.OCEAN) ||
								(j < width - 1 && map[i][j + 1].getBiome() != Biomes.OCEAN)) {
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
		this.islandMap = id.detectIslands(this);
	}

	/**
	 * Return if a building can be place in a given tile
	 *
	 * @param tile the tile where we want to place the building
	 * @return true if a building can be placed on the tile
	 **/
	public boolean canPlaceBuilding(Tile tile) {
		if (tile == null) return false;
		return tile.getBiome() != Biomes.OCEAN;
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
		System.out.println("isNextToOcean:" + isNextToOcean(posX, posY));
		if (building instanceof Port && !isNextToOcean(posX, posY))
			return;
		if (map[posX][posY].getBuilding() instanceof Army) {
			((Army) map[posX][posY].getBuilding()).addWarriors(1);
			return;
		}
		this.map[posX][posY].setBuilding(building);
	}

	/**
	 * checks if a given coordinate is next to an ocean
	 *
	 * @param x the X position
	 * @param y the Y position
	 * @return true if there is an Ocean in one or more of the four cardinal points
	 */
	private boolean isNextToOcean(int x, int y) {
		int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
		for (int[] dir : directions) {
			int newX = x + dir[0];
			int newY = y + dir[1];
			if (newX >= 0 && newX < length && newY >= 0 && newY < width) {
				System.out.println("Coord: " + newX + ", " + newY + ".");
				if (map[newX][newY].getBiome() == Biomes.OCEAN) {
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * returns the tile from the given coordinates
	 *
	 * @param x the x coordinate
	 * @param y the y coordinate
	 * @return the tile
	 */
	public Tile getTile(int x, int y) {
		return this.map[x][y];
	}

	/**
	 * prints the map...
	 */
	public void printMap() {
		System.out.print("   ");
		for (int x = 0; x < this.width; x++) {
			if (x % 2 == 0) {
				System.out.printf("\u001B[34m%2d\u001B[0m", x);
			} else {
				System.out.printf("%2d", x);
			}
		}
		System.out.printf("\t" + stringify("OCEAN", Biomes.OCEAN.color.bg) + "\t");
		System.out.printf(stringify("PLAIN", Biomes.PLAIN.color.bg) + "\t");
		System.out.printf(stringify("CROP", Biomes.CROP.color.bg) + "\t");
		System.out.printf(stringify("MOUNTAIN", Biomes.MOUNTAIN.color.bg) + "\t");
		System.out.printf(stringify("FOREST", Biomes.FOREST.color.bg) + "\t");
		System.out.print('\n');
		for (int i = 0; i < this.length; i++) {
			if (i % 2 == 0) {
				System.out.printf("\u001B[34m%2d\u001B[0m ", i);
			} else {
				System.out.printf("%2d ", i);
			}
			for (int j = 0; j < this.width; j++) {
				System.out.print(this.map[i][j]);
			}
			System.out.print('\n');
		}
	}

	/**
	 * upgrades a building (used in UpgradeAction)
	 *
	 * @param building the building to upgrade
	 */
	public void upgrade(Building building) {
		for (int i = 0; i < this.length; i++) {
			for (int j = 0; j < this.width; j++) {
				if (map[i][j].getBuilding() == building) {
					if (building instanceof Farm)
						this.map[i][j].setBuilding(new Exploitation(building.getOwner()));
					else if (building instanceof Army)
						this.map[i][j].setBuilding(new Camp(building.getOwner()));
				}
			}
		}
	}
}
