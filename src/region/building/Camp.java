package region.building;

import assets.Resource;

import java.util.HashMap;

/**
 * Class representing a Camp in Ares
 */
public class Camp extends Building {
    public Camp() {
        super("Camp", new HashMap<>() {{
            put(Resource.WOOD, 2);
            put(Resource.ORES, 3);
        }});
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
