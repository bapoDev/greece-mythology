package region;

import assets.Biomes;

import java.util.LinkedList;
import java.util.Queue;

/**
 * TODO : for later game logic
 */
public class IslandDetector
{
	private final int[][] islandMap;
	private final Map map;

	public IslandDetector(Map map) {
		this.map = map;
		this.islandMap = new int[map.length][map.width];
	}

	/**
	 * detects the islands and gives them an ID
	 */
	public int[][] detectIslands(Map map) {
		int idAccumulator = 1;
		Queue<int[]> tileQueue = new LinkedList<>();
		for (int x = 0; x < map.length; x++) {
			for (int y = 0; y < map.width; y++) {
				if (islandMap[x][y] == 0) {
					enqueueTile(x, y, tileQueue, map.length, map.width);

					while(!tileQueue.isEmpty()) {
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