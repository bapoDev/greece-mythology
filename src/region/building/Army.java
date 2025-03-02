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
        return "A";
    }
}
