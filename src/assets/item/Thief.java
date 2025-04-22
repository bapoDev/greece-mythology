package assets.item;

import java.util.HashMap;

import assets.Resource;

public class Thief extends Item {

    private static final String name = "Thief";
    private static final HashMap<Resource,Integer> cost  = new HashMap<Resource,Integer>() {{
        put(Resource.ORES, 1);
        put(Resource.WOOD, 1);
        put(Resource.WHEAT, 1);
    }};

    /**
     * constructor for Thief
     */
    public Thief(){
        super(name,cost);
        this.description = "Chose a ressource and steal it from the other player's inventory.";
    }

    @Override
	public void use() {

    }
}
