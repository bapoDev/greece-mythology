package assets.action;

import java.util.HashMap;

import extension.Demeter;
import extension.ares.Ares;
import region.Map;
import region.Tile;
import core.Player;
import core.Game;
import assets.Resource;
import region.building.*;
import utils.ChoiceControl;

/**
 * class for BuildAction
 */
public class BuildAction extends Action {
	// the map
	private final Map map;
	// the list of buildings that can be built
	private Building[] buildingList;

	/**
	 * constructor for BuildAction
	 * @param pPlayer the player that builds something
	 * @param map the map
	 * @param game the game
	 */
	public BuildAction(Player pPlayer, Map map, Game game) {
		super(pPlayer);
		this.map = map;
		// the game
		if (game.getExt() instanceof Demeter) {
			buildingList = new Building[]{new Farm(this.player), new Port(this.player)};
		} else if (game.getExt() instanceof Ares) {
			buildingList = new Building[]{new Army(this.player), new Camp(this.player), new Port(this.player), new Farm(this.player)};
		}
	}

	/**
	 * @see Action#run()
	 */
	public void run() {
		Tile tile = chooseTile();
		if (!this.map.canPlaceBuilding(tile)) return;
		Building building = chooseBuilding();
		if (building == null) {
			System.out.println("The Action was cancelled");
			return;
		}
		build(building, tile);
	}

	/**
	 * Display the List of available building
	 *
	 * @return the List of available building in string format
	 */
	private String printBuilding() {
		StringBuilder result = new StringBuilder();
		result.append("=====Building=====\n");
		for (int index = 1; index <= buildingList.length; index++) {
			result.append(index).append(" : ").append(buildingList[index - 1].getName()).append("\n");
		}
		result.append("===============\n 0 : Cancel");
		return result.toString();
	}

	/**
	 * manage the choice of building of the player
	 *
	 * @return the building chosen
	 */
	private Building chooseBuilding() {
		int output = ChoiceControl.inputControl(0, this.buildingList.length, printBuilding());
		if (output == 0) return null;
		return this.buildingList[output - 1];
	}

	/**
	 * manage the choice of tile of the player
	 *
	 * @return the tile chosen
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
	 * @param building the building chosen
	 * @param tile     the tile chosen
	 */
	private void build(Building building, Tile tile) {
		if (!canBuild(building)) {
			// the error message (duh)
			String errorMessage = "you can't build the building";
			System.out.println(errorMessage);
			return;
		}
		// the success message
		String placedMessage = "the building was placed";
		System.out.println(placedMessage);
		HashMap<Resource, Integer> cost = building.getCost();
		for (Resource element : cost.keySet()) {
			this.player.removeResources(element, cost.get(element));
		}
		this.player.addBuilding(building);
		building.setTile(tile);
		tile.setBuilding(building);
		if (building instanceof Army) {
			this.player.removeWarriors(10);
		} else if (building instanceof Camp) {
			this.player.removeWarriors(15);
		}
	}

	/**
	 * check if there's a missing resource or a missing quantity
	 *
	 * @param building the chosen building
	 * @return if the player can buy the item
	 */
	public boolean canBuild(Building building) {
		HashMap<Resource, Integer> playerResources = this.player.getResources();
		HashMap<Resource, Integer> cost = building.getCost();
		for (Resource element : cost.keySet()) {
			if (!playerResources.containsKey(element)) return false;  //Missing resource
			if (playerResources.get(element) < cost.get(element)) return false; //Not enough resources
		}
		return true;
	}

}
