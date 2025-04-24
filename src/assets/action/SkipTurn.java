package assets.action;

import core.Player;

/**
 * class for SkipTurn, fake action that is used to skip a turn
 */
public class SkipTurn extends Action{

	/**
	 * constructor for SkipTurn
	 * @param player the player performing the action
	 */
	public SkipTurn(Player player) {
		super(player);
	}

	@Override
	public void run() {}
}
