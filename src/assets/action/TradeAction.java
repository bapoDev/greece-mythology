package assets.action;


import assets.Resource;
import core.Player;
import utils.ChoiceControl;

public class TradeAction extends Action {

	private Resource[] playerResources;
	protected int nbResourcesToTrade = 3;
	protected int nbResourcesToGive = 1;

	public TradeAction(Player pPlayer){
		super(pPlayer);
		// was genius, but threw an exception :p
		Object[] resources = pPlayer.getResources().keySet().toArray();
		this.playerResources = new Resource[resources.length];
		for (int i = 0; i < resources.length; i++) {
			this.playerResources[i] = (Resource) resources[i];
		}
	}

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

	private String printResource(){
		String result = "";
		result +="=====Resources=====\n";
		for (int index = 1; index<=this.playerResources.length-1;index++) {
			result += (index +" : "+ this.playerResources[index] +"\n");
		}
		result +="===============\n 0 : Cancel";
		return result;
	}

	private Resource resourceToTrade(){
		int output = ChoiceControl.inputControl(0, this.playerResources.length, printResource());
		if(output == 0) return null;
		return this.playerResources[output];
	}

	private void trade(Resource resource, Resource newResource){
		this.player.removeResources(resource, nbResourcesToTrade);
		this.player.addResources(newResource, nbResourcesToGive);
	}

	public boolean canTrade(Resource resource){
		return this.player.getResources().get(resource) >= nbResourcesToTrade;
	}
}