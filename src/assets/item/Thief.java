package assets.item;

import java.util.HashMap;

import assets.Resource;

/**
 * class for Thief
 */
public class Thief extends Item {

    // the name of the item
    private static final String name = "Thief";
    // the cost of the item
    private static final HashMap<Resource,Integer> cost  = new HashMap<>() {{
		put(Resource.ORES, 1);
		put(Resource.WOOD, 1);
		put(Resource.WHEAT, 1);
	}};

    /**
     * constructor for Thief
     */
    public Thief(){
        super(name,cost);
        this.description = "Choose a resource and steal it from the other player's inventory.";
    }

    /**
     * @see Item#use()
     */
    @Override
	public void use() {

    }
}
