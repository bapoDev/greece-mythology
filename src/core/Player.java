package core;

import java.util.ArrayList;
import java.util.HashMap;
import assets.Resource;
import  assets.action.*;
import assets.item.Item;
import extension.ares.objectives.Objective;
import region.building.Building;

/**
 * Class representing a player in the game.
 */
public class Player {
	// the playerID
	private final int playerId;
	// the player's name
	private final String name;
	// the player's resources
	private final HashMap<Resource, Integer> resources;
	// the player's inventory
	private final ArrayList<Item> inventory;
	// the list of buildings owned by the player
	private final ArrayList<Building> buildingsList;
	// the objective of the player, only used for Ares
	private Objective objective;
	// the possible actions for the player
	private final ArrayList<Action> actionList;
	// the score, for Demeter only
	private int score;
	// if the player has a port or not
	private boolean hasPort = false;
	// the player's base island ID, the base island is the first island the player chose
	private int baseIsland;
	// the number of warriors
	private int warriors;

	/**
	 * Initializes a player with a unique ID and name.
	 *
	 * @param playerId Unique identifier for the player.
	 * @param name Name of the player.
	 */
	public Player(int playerId, String name) {
		this.playerId = playerId;
		this.name = name;
		this.resources = new HashMap<>();
		this.resources.put(Resource.WOOD, 0);
		this.resources.put(Resource.SHEEP, 0);
		this.resources.put(Resource.WHEAT, 0);
		this.resources.put(Resource.ORES, 0);
		this.inventory = new ArrayList<>();
		this.buildingsList = new ArrayList<>();
		this.score = 0;
		this.actionList = new ArrayList<>();
	}


	/**
	 * Add an action to the action list
	 * @param pAction the chosen action
	 */
	public void addAction(Action pAction){
		this.actionList.add(pAction);
	}

	/**
	 * Returns the player's name.
	 *
	 * @return core.Player's name.
	 */
	public String getName() {
		return name;
	}

	/**
	 * Returns the player's resources.
	 *
	 * @return HashMap containing player's resources.
	 */
	public HashMap<Resource, Integer> getResources() {
		return resources;
	}

	/**
	 * Returns the player's items.
	 *
	 * @return ArrayList containing player's items.
	 */
	public ArrayList<Item> getInventory() {
		return this.inventory;
	}

	/**
	 * Add an item to the player's inventory.
	 *
	 * @param item the item to add
	 */
	public void addItem(Item item) {
		this.inventory.add(item);
	}

	/**
	 * remove an item to the player's inventory.
	 *
	 * @param item the item to remove
	 */
	public void removeItem(Item item) {
		this.inventory.remove(item);
	}

	/**
	 * Returns the player's id.
	 *
	 * @return core.Player's id.
	 */
	public int getPlayerId() {
		return this.playerId;
	}

	/**
	 * Returns the player's score.
	 *
	 * @return core.Player's score.
	 */
	public int getScore() {
		return score;
	}

	/**
	 * Remove a given amount of resources to the player's inventory.
	 *
	 * @param resourceType Type of resource to remove.
	 * @param amount Amount of resource to remove.
	 * @throws IllegalArgumentException if the resource type is invalid.
	 */
	public void removeResources(Resource resourceType, int amount){
		if (resources.containsKey(resourceType)) {
			if (resources.get(resourceType) >= amount) {
				resources.put(resourceType, resources.get(resourceType) - amount);
			} else {
				resources.put(resourceType, 0);
			}
		} else {
			throw new IllegalArgumentException("Invalid resource type.");
		}
	}

	/**
	 * Adds a given amount of resources to the player's inventory.
	 *
	 * @param resourceType Type of resource to add.
	 * @param amount Amount of resource to add.
	 * @throws IllegalArgumentException if the resource type is invalid.
	 */
	public void addResources(Resource resourceType, int amount) {
		if (resources.containsKey(resourceType)) {
			resources.put(resourceType, resources.get(resourceType) + amount);
		} else {
			throw new IllegalArgumentException("Invalid resource type.");
		}
	}

	/**
	 * Exchanges 3 of the same resource for another resource.
	 *
	 * @param givenResource Resource to give (must have at least 3).
	 * @param receivedResource Resource to receive.
	 * @throws IllegalArgumentException if the player does not have enough resources to exchange.
	 */
	public void exchangeResources(Resource givenResource, Resource receivedResource) {
		if (resources.getOrDefault(givenResource, 0) >= 3) {
			resources.put(givenResource, resources.get(givenResource) - 3);
			resources.put(receivedResource, resources.getOrDefault(receivedResource, 0) + 1);
		} else {
			throw new IllegalArgumentException("Not enough resources to exchange.");
		}
	}

	/**
	 * prints the player's resources
	 */
	public String getRes() {
		return this.resources.toString();
	}

	/**
	 * returns the action from the actionList
	 * @param index the index of the actionList
	 * @return the action at the given index
	 */
	public Action getAction(int index){
		return this.actionList.get(index);
	}

	/**
	 * Get the buildingList of the player
	 * @return the buildingList of the player
	 */
	public ArrayList<Building> getBuildingList(){
		return this.buildingsList;
	}

	/**
	 * Add a building to the list of building
	 * @param building the building to add to the list
	 */
	public void addBuilding(Building building){
		this.buildingsList.add(building);
	}

	/**
	 * remove a building in the list of building
	 * @param building the building to remove of the list
	 */
	public void removeBuilding(Building building){
		this.buildingsList.remove(building);
	}

	/**
	 * sets the score of the player
	 * @param score the score to set
	 */
	public void setScore(int score) {
		this.score = score;
	}

	/**
	 * returns the port status
	 * @return the port status
	 */
	public boolean getHasPort() {
		return this.hasPort;
	}

	/**
	 * sets if the player has a port, updated every turn
	 * @param b true if the player has a port, false otherwise
	 */
	public void setHasPort(boolean b) {
		this.hasPort = b;
	}

	/**
	 * returns the base island
	 * @return the base island
	 */
	public int getBaseIsland() {
		return baseIsland;
	}

	/**
	 * sets the base island for the player
	 * @param baseIsland the island ID
	 */
	public void setBaseIsland(int baseIsland) {
		this.baseIsland = baseIsland;
	}

	/**
	 * returns the number of warriors
	 * @return the number of warriors
	 */
	public int getWarriors() {
		return this.warriors;
	}

	/**
	 * adds a certain number of warriors to the player's inventory
	 * @param numberOfWarriors the number of warriors to add
	 */
	public void addWarriors(int numberOfWarriors) {
		this.warriors += numberOfWarriors;
	}

	/**
	 * remove a certain number of warriors to the player's inventory
	 * @param i the number of warriors to remove
	 */
	public void removeWarriors(int i) {
		this.warriors -= i;
	}

	/**
	 * sets the objective
	 * @param obj the objective
	 */
	public void setObjective(Objective obj) {
		this.objective = obj;
	}

	/**
	 * returns the objective
	 * @return the objective
	 */
	public Objective getObjective() {
		return this.objective;
	}
}
