package region.building;

import core.Player;
import assets.Resource;

import java.util.HashMap;

/**
 * Class representing a Port in Ares and Demeter
 */
public class Port extends Building {

    public final int points = 0;

    /**
     * constructor for Port
     * @param owner the owner of the building
     */
    public Port(Player owner) {
        super("Port", new HashMap<>() {{
            put(Resource.WOOD, 1);
            put(Resource.SHEEP, 2);
        }}, owner);
    }

    /**
     * @see Building#getUpgradeCost()
     * @return the upgrade cost
     */
    @Override
    public HashMap<Resource, Integer> getUpgradeCost() {
        return null;
    }

    /**
     * @see Building#produce()
     * @return the production of the building
     */
    @Override
    public HashMap<Resource, Integer> produce() {
        return new HashMap<>();
    }

    /**
     * @see Building#toMapIcon()
     * @return the map icon
     */
    public String toMapIcon() {
        return "P";
    }
}
