package extension.ares.objectives;

import core.Player;
import core.Game;
import region.building.Building;

/**
 * class for Conquer
 */
public class Conquer implements Objective {

	// the game
	private final Game game;

	/**
	 * constructor for Conquer
	 * @param game the game
	 */
	public Conquer(Game game) {
		this.game = game;
	}

	/**
	 * checks if the objective is done, here if the player has 15 tiles
	 * @param player the player
	 * @return tru if it's done, false otherwise
	 */
	public boolean isDone(Player player) {
		int res = 0;
		for (int x = 0; x < game.map.length; x++) {
			for (int y = 0; y < game.map.width; y++) {
				Building buil = game.map.getTile(x, y).getBuilding();
				if (buil != null) {
					if (buil.getOwner() == player) {
						res++;
					}
				}
			}
		}
		return res >= 15;
	}

	/**
	 * gets the objective description
	 * @return the objective description
	 */
	@Override
	public String toText() {
		return "You have to conquer 15 tiles to win !";
	}
}
