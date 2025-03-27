package assets.action;

import java.util.HashMap;

import region.Map;
import region.Tile;
import core.Player;
import assets.Resource;
import region.building.*;
import utils.ChoiceControl;

public class BuildAction extends Action{
    private Map map;
    private Building[] buildingList ={new Army(), new Camp(), new Exploitation(), new Farm(), new Port()};
    private String placedMessage = "the building was placed";
    private String errorMessage = "you can't building the building";

    public BuildAction(Player pPlayer, Map map){
        super(pPlayer);
        this.map = map;
    }

    public void run(){
        Tile tile = chooseTile();
        if (!this.map.canPlaceBuilding(tile)) return;
        Building building = chooseBuilding();
        if (building == null) {
            System.out.println("The Action was cancelled");
            return;
        }
        build(building,tile);
    }

    
    private String printBuilding(){
        String result = "";
        result +="=====Building=====\n";
        for (int index = 1; index<=buildingList.length;index++) {
            result += (index +" : "+ buildingList[index-1].getName() +"\n");
        }
        result +="===============\n 0 : Cancel";
        return result;
    }

    private Building chooseBuilding(){
        int output = ChoiceControl.inputControl( 0, this.buildingList.length,  printBuilding());
        if(output == 0) return null;
        return this.buildingList[output];
    }

    private Tile chooseTile(){
        int xPos = ChoiceControl.inputControl( 0, this.map.size-1,  "witch tile to choose ? x : ");
        int yPos = ChoiceControl.inputControl( 0, this.map.size-1,  "witch tile to choose ? y : ");
        return this.map.getTile(xPos,yPos);
    }

    private void build(Building building, Tile tile){
        if(!canBuild(building)) System.out.println(errorMessage);
        System.out.println(placedMessage);
        HashMap<Resource,Integer> cost = building.getCost();
        for (Resource element : cost.keySet()) {
            this.player.removeResources(element, cost.get(element));
        }
        building.setOwner(this.player.getPlayerId());
        this.player.addBuilding(building);
        tile.setBuilding(building);
    }

    /**
     * check if there's a missing ressource or a missing quantity
     * @param building the choosen building
     * @return if the player can buy the item
     */
    private boolean canBuild(Building building){
        HashMap<Resource,Integer> playerResources = this.player.getResources();
        HashMap<Resource,Integer> cost = building.getCost();
        for (Resource element : cost.keySet()) {
            if(!playerResources.containsKey(element)) return false;  //Missing resource
            if(playerResources.get(element) < cost.get(element)) return false; //Not enough ressource
        }
        return true;
    }

}
