package assets.item;

import java.util.HashMap;

import assets.Resource;
import assets.action.AttackAction;
import core.Player;
import core.Game;

public class PhantomDagger extends Item{
    private static final String name = "Phantom Dagger";
    private static final HashMap<Resource,Integer> cost  = new HashMap<Resource,Integer>() {{
        put(Resource.ORES, 1);
        put(Resource.WOOD, 1);
    }};
    private Player player;
    private Game game;

    /**
     * constructor for PhantomDagger
     */
    public PhantomDagger(Player player, Game game){
        super(name,cost);
        this.description = "When used, let the player roll an other dice. Automatically triggers an attack.";
        this.player =player;
        this.game = game;
    }

    /**
     * do nothing (used in action)
     */
    @Override
	public void use() {
        AttackAction attack = new AttackAction(this.player, game);
    }
}
