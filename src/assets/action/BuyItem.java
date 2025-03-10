package assets.action;

import java.util.HashMap;
import assets.Resource;
import assets.*;

public class BuyItem extends Action {
    private String item;
    private HashMap<Resource, Integer> cost;

    private String confirmMessage = "Not my place to say, really, but sometimes things are more interesting if you keep a level playing field, don't you find?";
    private String errorMessage = "Not enough cash, stranger!";
    private String goodbyeMessage = "Come back anytime.";

    public BuyItem(Player pPlayer,String pMessage) {
        super(pPlayer,pMessage);
        this.item = "thief";
        this.cost = new HashMap<Resource,Integer>();
        this.cost.put(Resource.ORES, 1);
        this.cost.put(Resource.WOOD, 1);
        this.cost.put(Resource.WHEAT, 1);
    }

    public HashMap<Resource, Integer> getCost() {
        return cost;
    }

    public void run(){
        System.out.println(confirmMessage);
        System.out.println(goodbyeMessage);
    }

    public boolean canBuyItem(){
        //TODO
        HashMap<Resource,Integer> inventory = this.player.getInventory();
        if(player)
        return true;
    }
}
