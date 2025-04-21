package assets.action;

import java.util.ArrayList;
import java.util.HashMap;


import core.Player;
import assets.Resource;
import region.Map;
import region.building.*;
import utils.ChoiceControl;

public class UpgradeAction extends Action{
	/** the list of the player's building */
	private ArrayList<Building> buildingList;
	/** The message if the action was performed corectly */
	private String upgradeMessage = "the building was upgraded";
	/** The message if the action can't be perform */
	private String errorMessage = "you can't upgrade the building";
	/** THe map of the game */
	private Map map;

	/**
     * Build a object "UpgradeAction" 
     * @param pPlayer The player that perform the action
	 * @param map the map of the game
     */
	public UpgradeAction(Player pPlayer, Map map){
		super(pPlayer);
		this.buildingList = pPlayer.getBuildingList();
		this.map = map;
	}

	/**
	 * @see Action#run()
	 */
	public void run(){
		Building building = chooseBuilding();
		if(building == null){
			System.out.println("The action was cancelled");
			return;
		}
		if(!canUpgrade(building)) return;
		upgrade(building);
	}


	/**
     * Display the Player's building in a String format
     * @return the Player's building in a String format
     */
	public String printBuilding(){
		String result = "";
		result +="=====Building=====\n";
		for (int index = 1; index<=buildingList.size();index++) {
			result += (index +" : "+ buildingList.get(index-1).getName() +"\n");
		}
		result +="===============\n 0 : Cancel";
		return result;
	}

	/**
     * Get a building that the player will chose
     * @return the choosen building
     */
	public Building chooseBuilding(){
		int output = ChoiceControl.inputControl( 0, this.buildingList.size(),  printBuilding());
		if(output == 0) return null;
		return this.buildingList.get(output-1);
	}


	/**
	 * Remove the Player's Resource and place the building on the map
	 * @param building the choosen building
	 */
	public void upgrade(Building building){
		if(!canUpgrade(building)) System.out.println(errorMessage);
		System.out.println(upgradeMessage);
		HashMap<Resource,Integer> cost = building.getCost();
		for (Resource element : cost.keySet()) {
			this.player.removeResources(element, cost.get(element));
		}
		this.map.upgrade(building);
	}

	/**
	 * check if there's a missing ressource or a missing quantity
	 * @param building the choosen building
	 * @return if the player can Upgrade the building
	 */
	public boolean canUpgrade(Building building){
		if(!building.canBeUpgraded()) return false;

		HashMap<Resource,Integer> playerResources = this.player.getResources();
		HashMap<Resource,Integer> cost = building.getUpgradeCost();
		for (Resource element : cost.keySet()) {
			if(!playerResources.containsKey(element)) { //Missing resource
				System.out.println("You don't even have " + element);
				return false;
			}
			if(playerResources.get(element) < cost.get(element)) { //Not enough ressource
				System.out.println("You don't have enough of " + element);
				return false;
			}
		}
		return true;
	}

}