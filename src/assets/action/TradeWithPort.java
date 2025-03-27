package assets.action;

import core.Player;

public class TradeWithPort extends TradeAction{
    public TradeWithPort(Player player){
        super(player);
        this.nbResourcesToTrade = 2;
    }
}
