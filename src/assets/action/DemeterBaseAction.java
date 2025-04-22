package assets.action;

import core.Player;
import core.Game;
import region.Map;
import region.Tile;
import region.building.Building;
import region.building.Farm;
import utils.ChoiceControl;

public class DemeterBaseAction extends Action {
	private final Map map;
	private final Game game;
	private String placedMessage = "the building was placed";
	private String errorMessage = "you can't build the building";

	public DemeterBaseAction(Player pPlayer, Map map, Game game) {
		super(pPlayer);
		this.map = map;
		this.game = game;
	}

	/**
	 * @see Action#run()
	 */
	public void run() {
		Tile tile = chooseTile();
		if (!this.map.canPlaceBuilding(tile)) return;
		Building farm = new Farm(this.player);
		build(farm, tile);
	}

	/**
	 * manage the choice of tile of the player
	 *
	 * @return the tile choosen
	 */
	private Tile chooseTile() {
		int xPos = ChoiceControl.inputControl(0, this.map.length - 1, "witch tile to choose ? x : ");
		int yPos = ChoiceControl.inputControl(0, this.map.width - 1, "witch tile to choose ? y : ");
		if (this.player.getBaseIsland() == 0) this.player.setBaseIsland(map.islandMap[xPos][yPos]);
		if (this.player.getBaseIsland() == map.islandMap[xPos][yPos] || this.player.getHasPort())
			return this.map.getTile(xPos, yPos);
		return null;
	}

	/**
	 * Add the building to the game with the player's ownership
	 *
	 * @param building the building choosen
	 * @param tile     the tile choosen
	 */
	private void build(Building building, Tile tile) {
		if (tile == null) return;
		System.out.println(placedMessage);
		this.player.addBuilding(building);
		building.setTile(tile);
		tile.setBuilding(building);
	}

}
