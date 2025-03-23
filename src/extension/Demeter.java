package extension;

import core.Player;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 * Class representing a player in the Demeter version of the game.
 * <p>
 * This class extends the base Player class and adds specific rules and actions 
 * unique to the Demeter game mode, such as resource management, special buildings, 
 * and the ability to use thieves.
 */
public class Demeter extends Player {
    private int farmCount;
    private int ports;
    
    /**
     * Initializes a Demeter player with a unique ID and name.
     *
     * @param playerId Unique identifier for the player.
     * @param name Name of the player.
     */
    public Demeter(int playerId, String name) {
        super(playerId, name);
        this.farmCount = 0;
        this.ports = 0;
    }

    /**
     * Checks if the player has the required resources to perform an action.
     *
     * @param cost A HashMap representing the resource requirements.
     * @return True if the player has enough resources, false otherwise.
     */
    public boolean hasResources(HashMap<String, Integer> cost) {
        HashMap<String, Integer> inventory = getInventory();
        for (Map.Entry<String, Integer> entry : cost.entrySet()) {
            if (inventory.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Removes a specific amount of resources from the player's inventory.
     *
     * @param cost A HashMap representing the resources to remove.
     * @throws IllegalArgumentException if the player does not have enough resources.
     */
    public void removeResources(HashMap<String, Integer> cost) {
        if (!hasResources(cost)) {
            throw new IllegalArgumentException("Not enough resources.");
        }
        HashMap<String, Integer> inventory = getInventory();
        for (Map.Entry<String, Integer> entry : cost.entrySet()) {
            inventory.put(entry.getKey(), inventory.get(entry.getKey()) - entry.getValue());
        }
    }

    /**
     * Builds a farm, increasing the farm count and giving 1 point.
     *
     * @throws IllegalArgumentException if the player does not have enough resources.
     */
    public void buildFarm() {
        HashMap<String, Integer> cost = new HashMap<>();
        cost.put("wood", 2);
        cost.put("wheat", 1);

        if (!hasResources(cost)) {
            throw new IllegalArgumentException("Not enough resources to build a farm.");
        }
        removeResources(cost);
        farmCount++;
        addScore(1);
        System.out.println(getName() + " has built a farm and gained 1 point!");
    }

    /**
     * Builds a port, allowing the player to exchange resources more efficiently.
     *
     * @throws IllegalArgumentException if the player does not have enough resources.
     */
    public void buildPort() {
        HashMap<String, Integer> cost = new HashMap<>();
        cost.put("wood", 3);
        cost.put("ore", 2);

        if (!hasResources(cost)) {
            throw new IllegalArgumentException("Not enough resources to build a port.");
        }
        removeResources(cost);
        ports++;
        addScore(2);
        System.out.println(getName() + " has built a port and gained 2 points!");
    }

    /**
     * Upgrades a farm into an exploitation, giving extra benefits.
     *
     * @throws IllegalArgumentException if the player does not have enough resources.
     */
    public void upgradeFarm() {
        if (farmCount == 0) {
            throw new IllegalArgumentException("No farms to upgrade.");
        }

        HashMap<String, Integer> cost = new HashMap<>();
        cost.put("wood", 1);
        cost.put("wheat", 2);
        cost.put("ore", 1);

        if (!hasResources(cost)) {
            throw new IllegalArgumentException("Not enough resources to upgrade the farm.");
        }
        removeResources(cost);
        addScore(2);
        System.out.println(getName() + " has upgraded a farm into an exploitation and gained 2 points!");
    }

    /**
     * Exchanges resources using a port (2:1 ratio instead of 3:1).
     *
     * @param givenResource Resource to exchange.
     * @param receivedResource Resource to receive.
     * @throws IllegalArgumentException if the player does not have enough resources.
     */
    public void portExchange(String givenResource, String receivedResource) {
        if (ports == 0) {
            throw new IllegalArgumentException("You need a port to exchange resources efficiently.");
        }

        HashMap<String, Integer> inventory = getInventory();
        if (inventory.getOrDefault(givenResource, 0) < 2) {
            throw new IllegalArgumentException("Not enough " + givenResource + " to exchange.");
        }
        inventory.put(givenResource, inventory.get(givenResource) - 2);
        inventory.put(receivedResource, inventory.getOrDefault(receivedResource, 0) + 1);
        System.out.println(getName() + " has exchanged 2 " + givenResource + " for 1 " + receivedResource + " using a port.");
    }

    /**
     * Buys a thief by spending resources.
     *
     * @throws IllegalArgumentException if the player does not have enough resources.
     */
    public void buyThief() {
        HashMap<String, Integer> cost = new HashMap<>();
        cost.put("ore", 2);
        cost.put("wheat", 1);

        if (!hasResources(cost)) {
            throw new IllegalArgumentException("Not enough resources to buy a thief.");
        }
        removeResources(cost);
        System.out.println(getName() + " has bought a thief!");
    }

    /**
     * Plays a thief to steal one resource from each other player.
     *
     * @param players List of all players in the game.
     */
    public void playThief(List<Demeter> players) {
        for (Demeter player : players) {
            if (!player.equals(this)) {
                HashMap<String, Integer> inventory = player.getInventory();
                for (String resource : inventory.keySet()) {
                    if (inventory.get(resource) > 0) {
                        inventory.put(resource, inventory.get(resource) - 1);
                        this.addResources(resource, 1);
                        System.out.println(getName() + " has stolen 1 " + resource + " from " + player.getName() + "!");
                        break;
                    }
                }
            }
        }
    }

    /**
     * Checks the victory condition for Demeter.
     * In Demeter, a player wins when they reach a score of 12.
     *
     * @return True if the player has won, false otherwise.
     */
    @Override
    public boolean checkVictory() {
        return getScore() >= 12;
    }
}
