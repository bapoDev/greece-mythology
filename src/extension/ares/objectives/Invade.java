package extension.ares.objectives;

import core.Game;
import core.Player;
import region.building.Building;

import java.util.LinkedList;

import static utils.Dice.rollDice;

/**
 * class for Invade
 */
public class Invade implements Objective{

	// the game
	private final Game game;
	// the goal islandID
	private final int goal;

	/**
	 * constructor for Invade
	 * @param game the game
	 */
	public Invade(Game game) {
		this.game = game;
		LinkedList<Integer> islandList = new LinkedList<>();
		for (int i = 0; i < game.map.length; i++) {
			for (int j = 0; j < game.map.width; j++) {
				int currentIsland = game.map.islandMap[i][j];
				if (game.map.islandMap[i][j] != 0 && !(islandList.contains(currentIsland))) {
					islandList.add(currentIsland);
				}
			}
		}
		this.goal = islandList.get(rollDice(islandList.toArray().length));
	}

	/**
	 * checks if the objective is done
	 * @param player the player
	 * @return true if it's done, false otherwise
	 */
	public boolean isDone(Player player) {
		for (int x = 0; x < game.map.length; x++) {
			for (int y = 0; y < game.map.width; y++) {
				int currentIsland = game.map.islandMap[x][y];
				Building currentBuilding = game.map.getTile(x,y).getBuilding();
				if (currentIsland == goal && currentBuilding != null && currentBuilding.getOwner() == player) return true;
			}
		}
		return false;
	}

	/**
	 * returns the description
	 * @return the description
	 */
	public String toText() {
		return "You have to invade " + goal + " island to win the game!";
	}
}
