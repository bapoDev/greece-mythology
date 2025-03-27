package region.building;
import java.util.HashMap;

import assets.Resource;

/**
 * Class representing a building in the game
 */
public abstract class Building {
    private String name;
    private HashMap<Resource, Integer> cost;
    //*the id of the owner */
    private int owner;

    /**
     * Constructor for a building
     * @param name the name of the building
     * @param cost the cost in resources to build this building
     */
    public Building(String name, HashMap<Resource, Integer> cost) {
        this.name = name;
        this.cost = cost;
    }

    /**
     * Gets the name of the building
     * @return the name of the building
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the building
     * @param name the new name of the building
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the owner of the building
     * @return the owner of the building
     */
    public int getOwner() {
        return this.owner;
    }

    /**
     * Sets the owner of the building
     * @param owner the new owner of the building
     */
    public void setOwner(int owner) {
        this.owner = owner;
    }

    /**
     * Return if the building can be upgraded
     * @return if the building can be upgraded
     */
    public boolean canBeUpgraded() {
        return false; //Set to false by default
    }

    /**
     * Upgrade the building.
     * @return the Upgraded building
     */
    public Building upgrade(){
        System.out.println("test");
        return null;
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

}

