package region.building;

import assets.Resource;

import java.util.HashMap;

/**
 * Class representing a Farm in Demeter
 */
public class Farm extends Building {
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

    public String toMapIcon() {
        return "F";
    }
}
