package assets.action;

import assets.Resource;
import core.Player;
import region.Map;
import region.building.Building;
import utils.ChoiceControl;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * class for UpgradeAction
 */
public class UpgradeAction extends Action {
	/**
	 * the list of the player's building
	 */
	private final ArrayList<Building> buildingList;
	/**
	 * The map of the game
	 */
	private final Map map;

	/**
	 * Build an object "UpgradeAction"
	 *
	 * @param pPlayer The player that performs the action
	 * @param map     the map of the game
	 */
	public UpgradeAction(Player pPlayer, Map map) {
		super(pPlayer);
		this.buildingList = pPlayer.getBuildingList();
		this.map = map;
	}

	/**
	 * @see Action#run()
	 */
	public void run() {
		Building building = chooseBuilding();
		if (building == null) {
			System.out.println("The action was cancelled");
			return;
		}
		if (!canUpgrade(building)) return;
		upgrade(building);
	}


	/**
	 * Display the Player's building in a String format
	 *
	 * @return the Player's building in a String format
	 */
	public String printBuilding() {
		StringBuilder result = new StringBuilder();
		result.append("=====Building=====\n");
		for (int index = 0; index < buildingList.size(); index++) {
			result.append(index + 1).append(" : ").append(buildingList.get(index).getName()).append(" at the coordinates : X:").append(buildingList.get(index).getTile().posX).append(" Y:").append(buildingList.get(index).getTile().posY).append("\n");
		}
		result.append("===============\n 0 : Cancel");
		return result.toString();
	}

	/**
	 * Get a building that the player will choose
	 *
	 * @return the chosen building
	 */
	public Building chooseBuilding() {
		int output = ChoiceControl.inputControl(0, this.buildingList.size(), printBuilding());
		if (output == 0) return null;
		return this.buildingList.get(output - 1);
	}


	/**
	 * Remove the Player's Resource and place the building on the map
	 *
	 * @param building the chosen building
	 */
	public void upgrade(Building building) {
		String errorMessage = "you can't upgrade the building";
		if (!canUpgrade(building)) System.out.println(errorMessage);
		String upgradeMessage = "the building was upgraded";
		System.out.println(upgradeMessage);
		HashMap<Resource, Integer> cost = building.getCost();
		for (Resource element : cost.keySet()) {
			this.player.removeResources(element, cost.get(element));
		}
		this.map.upgrade(building);
	}

	/**
	 * check if there's a missing resource or a missing quantity
	 *
	 * @param building the chosen building
	 * @return if the player can Upgrade the building
	 */
	public boolean canUpgrade(Building building) {
		if (!building.canBeUpgraded()) return false;

		HashMap<Resource, Integer> playerResources = this.player.getResources();
		HashMap<Resource, Integer> cost = building.getUpgradeCost();
		for (Resource element : cost.keySet()) {
			if (!playerResources.containsKey(element)) { //Missing resource
				System.out.println("You don't even have " + element);
				return false;
			}
			if (playerResources.get(element) < cost.get(element)) { //Not enough resources
				System.out.println("You don't have enough of " + element);
				return false;
			}
		}
		return true;
	}

}