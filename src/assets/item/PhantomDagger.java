package assets.item;

import java.util.HashMap;

import assets.Resource;

public class PhantomDagger extends Item{
    private static final String name = "Phantom Dagger";
    private static final HashMap<Resource,Integer> cost  = new HashMap<Resource,Integer>() {{
        put(Resource.ORES, 1);
        put(Resource.WOOD, 1);
    }};

    /**
     * constructor for PhantomDagger
     */
    public PhantomDagger(){
        super(name,cost);
        this.description = "When used, let the player roll an other dice.";
    }
}
