package region;
import java.util.HashMap;

import assets.Resource;

/**
 * Class representing a building in the game
 */
public abstract class Building {
    private String name;
    private HashMap<Resource, Integer> cost;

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
        return "Building{name='" + name + "', cost=" + cost + "}";
    }
}

/**
 * Class representing an Army in Ares
 */
class Army extends Building {
    int warriors;

    public Army() {
        super("Army", new HashMap<>() {{
            put(Resource.WOOD, 1);
            put(Resource.SHEEP, 1);
            put(Resource.WHEAT, 1);
        }});
        this.warriors = 1;
    }

    @Override
    public HashMap<Resource, Integer> produce() {
        return new HashMap<>();
    }
}

/**
 * Class representing a Camp in Ares
 */
class Camp extends Building {
    public Camp() {
        super("Camp", new HashMap<>() {{
            put(Resource.WOOD, 2);
            put(Resource.ORES, 3);
        }});
    }

    @Override
    public HashMap<Resource, Integer> produce() {
        return new HashMap<>();
    }
}

/**
 * Class representing a Port in Ares and Demeter
 */
class Port extends Building {
    public Port() {
        super("Port", new HashMap<>() {{
            put(Resource.WOOD, 1);
            put(Resource.SHEEP, 2);
        }});
    }

    @Override
    public HashMap<Resource, Integer> produce() {
        return new HashMap<>();
    }
}

/**
 * Class representing a Farm in Demeter
 */
class Farm extends Building {
    public Farm() {
        super("Farm", new HashMap<>() {{
            put(Resource.WOOD, 1);
            put(Resource.ORES, 1);
        }});
    }

    @Override
    public HashMap<Resource, Integer> produce() {
        HashMap<Resource, Integer> production = new HashMap<>();
        production.put(Resource.WHEAT, 1);
        return production;
    }
}

/**
 * Class representing an Exploitation in Demeter
 */
class Exploitation extends Building {
    public Exploitation() {
        super("Exploitation", new HashMap<>() {{
            put(Resource.WOOD, 2);
            put(Resource.WHEAT, 1);
            put(Resource.SHEEP, 1);
        }});
    }

    @Override
    public HashMap<Resource, Integer> produce() {
        HashMap<Resource, Integer> production = new HashMap<>();
        production.put(Resource.WHEAT, 2);
        return production;
    }
}
