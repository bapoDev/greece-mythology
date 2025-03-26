package assets.action;

import java.util.HashMap;

import region.Map;
import region.Tile;
import core.Player;
import assets.Resource;
import region.building.*;
import utils.ChoiceControl;

public abstract class UpgradeAction extends Action{
    private Map map;
    //TODO : Make the list be the list of the player's building
    private Building[] buildingList ={new Army(), new Camp(), new Exploitation(), new Farm(), new Port()};
    private String upgradeMessage = "the building was upgraded";
    private String errorMessage = "you can't upgrade the building";

    public UpgradeAction(Player pPlayer, Map map){
        super(pPlayer);
        this.map = map;
    }

    public void run(){
        if (!this.map.canPlaceBuilding(tile)) return;
        Building building = chooseBuilding();
        Build(building,tile);
    }

    
    //TODO : Make the list be the list of the player's building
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


    public void upgrade(Building building, Tile tile){
        if(!canUpgrade(building)) System.out.println(errorMessage);
        System.out.println(upgradeMessage);
        HashMap<Resource,Integer> cost = building.getCost();
        for (Resource element : cost.keySet()) {
            this.player.removeResources(element, cost.get(element));
        }
        tile.setBuilding(building);
    }

    /**
     * check if there's a missing ressource or a missing quantity
     * @param building the choosen building
     * @return if the player can Upgrade the building
     */
    public boolean canUpgrade(Building building){
        if(!building.canBeUpgraded()) return false;

        HashMap<Resource,Integer> playerResources = this.player.getResources();
        HashMap<Resource,Integer> cost = building.upgrade().getCost();
        for (Resource element : cost.keySet()) {
            if(!playerResources.containsKey(element)) return false;  //Missing resource
            if(playerResources.get(element) < cost.get(element)) return false; //Not enough ressource
        }
        return true;
    }

}