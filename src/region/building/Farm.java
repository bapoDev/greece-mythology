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

    /**
     * @see Building#produce()
     * @return the production of the building
     */
    @Override
    public HashMap<Resource, Integer> produce() {
        HashMap<Resource, Integer> production = new HashMap<>();
        production.put(Resource.WHEAT, 1);
        return production;
    }

    /**
     * @see Building#canBeUpgraded()
     */
    @Override
    public boolean canBeUpgraded() {
        return true;
    }

    /**
     * Upgrade the building.
     * @return the Upgraded building
     */
    public Building upgrade(){
        Exploitation explo = new Exploitation();
        explo.setOwner(this.getOwner());
        return explo;
    }

    /**
     * @see Building#toMapIcon()
     * @return the map icon
     */
    public String toMapIcon() {
        return "F";
    }
}
