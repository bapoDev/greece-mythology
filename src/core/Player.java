
package core;

import java.util.ArrayList;
import java.util.HashMap;
import assets.Resource;
import  assets.action.*;
import assets.item.Item;
import region.building.Building;;

/**
 * Class representing a player in the game.
 * <p>
 * Each player has an inventory of resources, buildings, and specific attributes based on the game mode (Ares or Demeter). 
 * The player can perform actions such as gathering resources, exchanging them, and constructing buildings. 
 * The class also handles victory conditions.
 */
public class Player {
    private int playerId;
    private String name;
    private HashMap<Resource, Integer> resources;
    private ArrayList<Item> inventory;
    private ArrayList<Building> buildingsList;
    private int score;
    private String objective;
    private ArrayList<Action> actionList;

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
        this.inventory = new ArrayList<Item>();
        this.buildingsList = new ArrayList<Building>();
        this.score = 0;
        this.objective = null;
        this.actionList = new ArrayList<Action>();
    }


    /**
     * Add an action to the action list
     * @param pAction the choosen action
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
     * Add a item to the player's inventory.
     *
     * @param item the item to add
     */
    public void addItem(Item item) {
        this.inventory.add(item);
    }

    /**
     * remove a item to the player's inventory.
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
     * Adds points to the core.Player's score
     * 
     * @param points Number of points add
     */
    public void addScore(int points) {
        if (points > 0) {
            this.score += points;
        }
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
            resources.put(resourceType, resources.get(resourceType) - amount);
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
    public void printRes() {
        System.out.println(this.getName() + this.resources.toString());
    }

    /**
     * Checks if the player has met their victory conditions.
     *
     * @return True if the player wins, False otherwise.
     */
    public boolean checkVictory() {
        if (score >= 12) { // Victory condition for Demeter
            return true;
        }
        return objective != null && meetsObjective(); // Victory condition for Ares
    }

    /**
     * Checks if the player meets their specific goal.
     *
     * @return True if the goal is met, False otherwise.
     */
    private boolean meetsObjective() {
        // Placeholder for actual objective-checking logic
        return false;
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
     * Add a buiding to the list of building
     * @param building the building to add to the list
     */
    public void addBuilding(Building building){
        this.buildingsList.add(building);
    }

    /**
     * remove a buiding in the list of building
     * @param building the building to remove of the list
     */
    public void removeBuilding(Building building){
        this.buildingsList.remove(building);
    }
}
