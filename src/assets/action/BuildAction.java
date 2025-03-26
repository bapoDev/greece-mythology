package assets.action;

import java.util.HashMap;

import region.Map;
import region.Tile;
import core.Player;
import assets.Resource;
import region.building.*;
import utils.ChoiceControl;

public abstract class BuildAction extends Action{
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
        Build(building,tile);
    }

    
    public String printBuilding(){
        String result = "";
        result +="=====Building=====\n";
        for (int index = 0; index<buildingList.length;index++) {
            result += (index +" : "+ buildingList[index].getName() +"\n");
        }
        result +="===============\n";
        return result;
    }

    public Building chooseBuilding(){
        int output = ChoiceControl.inputControl( 0, this.buildingList.length-1,  printBuilding());
        return this.buildingList[output];
    }

    public Tile chooseTile(){
        int xPos = ChoiceControl.inputControl( 0, this.map.size-1,  "witch tile to choose ? x : ");
        int yPos = ChoiceControl.inputControl( 0, this.map.size-1,  "witch tile to choose ? y : ");
        return this.map.getTile(xPos,yPos);
    }

    public void Build(Building building, Tile tile){
        if(!canBuild(building)) System.out.println(errorMessage);
        System.out.println(placedMessage);
        HashMap<Resource,Integer> cost = building.getCost();
        for (Resource element : cost.keySet()) {
            this.player.removeResources(element, cost.get(element));
        }
        tile.setBuilding(building);
    }

    /**
     * check if there's a missing ressource or a missing quantity
     * @param building the choosen building
     * @return if the player can buy the item
     */
    public boolean canBuild(Building building){
        HashMap<Resource,Integer> playerResources = this.player.getResources();
        HashMap<Resource,Integer> cost = building.getCost();
        for (Resource element : cost.keySet()) {
            if(!playerResources.containsKey(element)) return false;  //Missing resource
            if(playerResources.get(element) < cost.get(element)) return false; //Not enough ressource
        }
        return true;
    }

}
