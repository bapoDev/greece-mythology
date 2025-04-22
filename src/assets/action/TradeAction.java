package assets.action;


import assets.Resource;
import core.Player;
import utils.ChoiceControl;

public class TradeAction extends Action {

	private Resource[] playerResources;
	protected int nbResourcesToTrade = 3;
	protected int nbResourcesToGive = 1;

	/**
	 * Build a object "TradeAction"
	 * @param pPlayer The player that perform the action
	 */
	public TradeAction(Player pPlayer){
		super(pPlayer);
		// was genius, but threw an exception :p Too bad ! 
		Object[] resources = pPlayer.getResources().keySet().toArray();
		this.playerResources = new Resource[resources.length];
		for (int i = 0; i < resources.length; i++) {
			this.playerResources[i] = (Resource) resources[i];
		}
	}

	/**
	 * @see Action#run()
	 */
	public void run(){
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

	/**
	 * Display the Player's resource in String format
	 * @return the Player's resources in String format
	 */
	private String printResource(){
		String result = "";
		result +="=====Resources=====\n";
		for (int index = 0; index<=this.playerResources.length-1;index++) {
			result += (index+1 +" : "+ this.playerResources[index] +"\n");
		}
		result +="===============\n 0 : Cancel";
		return result;
	}

	/**
	 * Get the resource choosen by the player
	 * @return the resource choosen
	 */
	protected Resource resourceToTrade(){
		int output = ChoiceControl.inputControl(0, this.playerResources.length+1, printResource());
		if(output == 0) return null;
		return this.playerResources[output-1];
	}

	protected void trade(Resource resource, Resource newResource){
		this.player.removeResources(resource, nbResourcesToTrade);
		this.player.addResources(newResource, nbResourcesToGive);
	}

	/**
	 * if the player has enough ressources to tarde
	 * @param resource the choosen resource
	 * @return if the player can trade
	 */
	public boolean canTrade(Resource resource){
		return this.player.getResources().get(resource) >= nbResourcesToTrade;
	}
}