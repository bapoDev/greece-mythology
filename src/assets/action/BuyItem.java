import java.util.HashMap;

import assets.Resource;

public class BuyItem extends Action {
    private String item;
    private HashMap<Resource, Integer> cost;

    public BuyItem() {
        this.item = "thief";
        this.cost.put(Resource.ORES, 1);
        this.cost.put(Resource.WOOD, 1);
        this.cost.put(Resource.WHEAT, 1);
    }

    public HashMap<Resource, Integer> getCost() {
        return cost;
    }

    public String confirmMessage() {
        return ("Not my place to say, really, but sometimes things are more interesting if you keep a level playing field, don't you find?");
    }

    public String notEnoughCash() {
        return "Not enough cash, stranger!";
    }

    public String goodbyeMessage() {
        return "Come back anytime.";
    }

    public boolean canBuyItem(){
        //TODO
        return true;
    }
}
