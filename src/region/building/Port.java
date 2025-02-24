package region.building;

import assets.Resource;

import java.util.HashMap;

/**
 * Class representing a Port in Ares and Demeter
 */
public class Port extends Building {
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

    public String toMapIcon() {
        return "P";
    }
}
