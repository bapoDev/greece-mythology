package assets.action;

import assets.Resource;
import core.Player;
import region.Map;

public class TradeWithPort extends TradeAction{

	Map map;
    /**
	 * Build a object "TradeWithPort"
	 * @param player The player that perform the action
	 */
    public TradeWithPort(Player player){
        super(player);
        this.nbResourcesToTrade = 2;
    }

	/**
	 * @see Action#run()
	 */
	public void run(){
		if (!player.getHasPort()) {
			System.out.println("You don't have a port...");
			return;
		}
		System.out.println("Trade Menu\nSelect a resource to trade\n");
		Resource resource = resourceToTrade();
		if (!canTrade(resource)) {
			System.out.println("Not enough resources");
			return;
		}
		if (resource == null) {
			System.out.println("The Action was cancelled");
			return;
		}
		System.out.println("\nSelect a resource to recive\n");
		Resource newResource = resourceToTrade();
		if (newResource == null) {
			System.out.println("The Action was cancelled");
			return;
		}

		trade(resource,newResource);
	}
}
