package assets.action;

import java.util.HashMap;
import java.util.Iterator;

import assets.Resource;
import core.Player;
import region.Tile;
import region.building.Building;
import utils.ChoiceControl;

class TradeAction extends Action {

    private Resource[] playerResources;
    protected int nbResourcesToTrade = 3;
    protected int nbResourcesToGive = 1;

    public TradeAction(Player pPlayer){
        super(pPlayer);
        this.playerResources = (Resource[])pPlayer.getResources().keySet().toArray();
    }

    public void run(){
        Resource resource = resourceToTrade();
        if (!canTrade(resource)) {
            System.out.println("Not enough resources");
            return;
        }
        if (resource == null) {
            System.out.println("The Action was cancelled");
            return;
        }
        Resource newResource = resourceToTrade();
        if (newResource == null) {
            System.out.println("The Action was cancelled");
            return;
        }
        
        trade(resource,newResource);
    }

    private String printResource(){
        String result = "";
        result +="=====Your Resources=====\n";
        for (int index = 1; index<=this.playerResources.length;index++) {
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

    private boolean canTrade(Resource resource){
        return this.player.getResources().get(resource) >= nbResourcesToTrade;
    }
}