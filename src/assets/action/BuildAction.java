package assets.action;

import assets.Player;
import region.building.Building;

public abstract class BuildAction extends Action{
    private Building building;

    public BuildAction(Player pPlayer, Building pBuilding){
        super(pPlayer);
        this.building = pBuilding;
    }

    public void run(){
        //TODO
    }

}
