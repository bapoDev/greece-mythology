package region.building;

import assets.Resource;

import java.util.HashMap;

/**
 * Class representing an Army in Ares
 */
public class Army extends Building {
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

    public String toMapIcon() {
        return "A";
    }
}
