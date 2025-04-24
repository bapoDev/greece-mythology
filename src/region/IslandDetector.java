package region;

import assets.Biomes;

import java.util.LinkedList;
import java.util.Queue;

/**
 * class for IslandDetector
 */
public class IslandDetector {
	// the map of islands to give to the game
	private final int[][] islandMap;
	// the map
	private final Map map;

	/**
	 * constructor for IslandDetector
	 *
	 * @param map the map
	 */
	public IslandDetector(Map map) {
		this.map = map;
		this.islandMap = new int[map.length][map.width];
	}

	/**
	 * detects the islands and gives them an ID
	 *
	 * @param map the map
	 * @return int[][] containing the island IDs
	 */
	public int[][] detectIslands(Map map) {
		int idAccumulator = 1;
		Queue<int[]> tileQueue = new LinkedList<>();
		for (int x = 0; x < map.length; x++) {
			for (int y = 0; y < map.width; y++) {
				if (islandMap[x][y] == 0) {
					enqueueTile(x, y, tileQueue, map.length, map.width);

					while (!tileQueue.isEmpty()) {
						int[] current = tileQueue.remove();
						islandMap[current[0]][current[1]] = idAccumulator;
						if (map.getTile(current[0], current[1]).getBiome() != Biomes.OCEAN) {
							enqueueTile(current[0], current[1], tileQueue, map.length, map.width);
						}
					}
					idAccumulator++;
				}
			}
		}
		return islandMap;
	}

	/**
	 * enqueues all the tiles around the current tile
	 *
	 * @param x         the x position of the current tile
	 * @param y         the y position of the current tile
	 * @param tileQueue the tile queue to update
	 * @param length    the length of the map
	 * @param width     the width of the map
	 */
	private void enqueueTile(int x, int y, Queue<int[]> tileQueue, int length, int width) {
		int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
		for (int[] dir : directions) {
			int newX = x + dir[0];
			int newY = y + dir[1];
			if (newX >= 0 && newX < length && newY >= 0 && newY < width && islandMap[newX][newY] == 0) {
				if (map.getTile(newX, newY).getBiome() != Biomes.OCEAN) {
					tileQueue.add(new int[]{newX, newY});
				}
			}
		}
	}
}