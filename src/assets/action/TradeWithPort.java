package assets.action;

import core.Player;

public class TradeWithPort extends TradeAction{
    /**
	 * Build a object "TradeWithPort"
	 * @param player The player that perform the action
	 */
    public TradeWithPort(Player player){
        super(player);
        this.nbResourcesToTrade = 2;
    }
}
