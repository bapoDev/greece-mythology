package extension.ares.objectives;

import assets.action.BuildAction;
import core.Player;
import core.Game;
import region.building.Building;

/**
 * TODO : for Livrable 4
 */
public class Conquer implements Objective {

	private final Game game;

	public Conquer(Game game) {
		this.game = game;
	}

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
		return res > 15;
	}
}
