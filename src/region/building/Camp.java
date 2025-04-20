package region.building;

import core.Player;
import assets.Resource;

import java.util.HashMap;

/**
 * Class representing a Camp in Ares
 */
public class Camp extends Building {

    public final int points = 0;

    /**
     * constructor for Camp
     * @param owner the owner of the building
     */
    public Camp(Player owner) {
        super("Camp", new HashMap<>() {{
            put(Resource.WOOD, 2);
            put(Resource.ORES, 3);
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
        return "C";
    }
}
