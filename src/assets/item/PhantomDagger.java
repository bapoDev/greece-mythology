package assets.item;

import assets.Resource;
import assets.action.AttackAction;
import core.Game;
import core.Player;

import java.util.HashMap;

/**
 * class for PhantomDagger
 */
public class PhantomDagger extends Item {
	// the name of the item
	private static final String name = "Phantom Dagger";
	// the cost of the item
	private static final HashMap<Resource, Integer> cost = new HashMap<>() {{
		put(Resource.ORES, 1);
		put(Resource.WOOD, 1);
	}};
	// the player
	private final Player player;
	// the game
	private final Game game;

	/**
	 * constructor for PhantomDagger
	 *
	 * @param player the player using the item
	 * @param game   the game
	 */
	public PhantomDagger(Player player, Game game) {
		super(name, cost);
		this.description = "When used, let the player roll an other dice. Automatically triggers an attack.";
		this.player = player;
		this.game = game;
	}

	/**
	 * do nothing (used in action)
	 */
	@Override
	public void use() {
		AttackAction attack = new AttackAction(this.player, game);
		attack.run();
	}
}
