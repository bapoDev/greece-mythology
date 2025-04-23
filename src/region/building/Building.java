package region.building;
import java.util.HashMap;

import core.Player;
import assets.Resource;
import region.Tile;

/**
 * Class representing a building in the game
 */
public abstract class Building {
	public int points;
	private String name;
	private HashMap<Resource, Integer> cost;
	protected Tile tile;
    //*the id of the owner */
    protected Player owner;
	protected int warriors = 1;

	/**
	 * Constructor for a building
	 * @param name the name of the building
	 * @param cost the cost in resources to build this building
	 * @param owner the player that owns the building
	 */
	public Building(String name, HashMap<Resource, Integer> cost, Player owner, int points) {
		this.name = name;
		this.cost = cost;
		this.owner = owner;
		this.points = points;
	}

	/**
	 * Gets the name of the building
	 * @return the name of the building
	 */
	public String getName() {
		return name;
	}

	/**
     * Return if the building can be upgraded
     * @return if the building can be upgraded
     */
    public boolean canBeUpgraded() {
        return false; //Set to false by default
    }

	/**
	 * Gets the cost of the building
	 * @return a HashMap representing the resource cost
	 */
	public HashMap<Resource, Integer> getCost() {
		return cost;
	}

	/**
	 * Sets the cost of the building
	 * @param cost a HashMap representing the new resource cost
	 */
	public void setCost(HashMap<Resource, Integer> cost) {
		this.cost = cost;
	}

	public abstract HashMap<Resource, Integer> getUpgradeCost();

	/**
	 * Produces resources based on the type of building
	 * @return a HashMap containing produced resources
	 */
	public abstract HashMap<Resource, Integer> produce();

	/**
	 * Returns a string representation of the building
	 * @return a nicely formatted string representing the building
	 */
	@Override
	public String toString() {
		return "Building " + name + " | cost => " + cost;
	}

	/**
	 * returns the map icon of the building, usually a letter
	 * @return the map icon of the building
	 */
	public String toMapIcon() {
		return " ";
	}

	/**
	 * returns the owner of the building
	 * @return the owner of the building
	 */
	public Player getOwner() {
		return this.owner;
	}

	public void setTile(Tile tile) {
		this.tile = tile;
	}

	public int getWarriors() {
		return this.warriors;
	}

	public void removeWarriors(int numOfWarriors) {
		this.warriors -= numOfWarriors;
	}
}

