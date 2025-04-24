package assets.action;

import core.Player;
import region.Map;
import region.Tile;
import region.building.Building;
import region.building.Farm;
import utils.ChoiceControl;

/**
 * class for AresBaseAction, this is the basic action you get at the start of an Ares game
 */
public class AresBaseAction extends Action {
	// the map
	private final Map map;

	/**
	 * constructor for AresBaseAction
	 * @param pPlayer the player doing the action
	 * @param map the map
	 */
	public AresBaseAction(Player pPlayer, Map map) {
		super(pPlayer);
		this.map = map;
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
	 * manages the choice of tile
	 * 
	 * @return the chosen tile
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
	 * @param building the chosen building
	 * @param tile     the chosen tile
	 */
	private void build(Building building, Tile tile) {
		if (tile == null) return;
		// the message saying the building was placed successfully
		String placedMessage = "the building was placed";
		System.out.println(placedMessage);
		this.player.addBuilding(building);
		building.setTile(tile);
		tile.setBuilding(building);
	}
}
