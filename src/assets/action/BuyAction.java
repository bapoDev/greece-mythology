package assets.action;

import utils.*;
import core.Player;
import core.Game;
import java.util.HashMap;

import assets.*;
import assets.item.*;

public class BuyAction extends Action {
    private Item[] itemList;

    private final String welcomeMessage = "Got a selection of good things on sale, stranger!";
    private final String confirmMessage = "Not my place to say, really, but sometimes things are more interesting if you keep a level playing field, don't you find?";
    private final String errorMessage = "Not enough cash, stranger!";
    private final String buyMessage = "*laughs* Thank you! ";
    private final String goodbyeMessage = "Come back anytime.";

    /**
	 * Build a object "BuyAction"
	 * @param pPlayer The player that perform the action
	 */
    public BuyAction(Player pPlayer, Game game) {
        super(pPlayer);
        itemList = new Item[]{new Thief(), new PhantomDagger(pPlayer, game), new Warrior()};
    }

    /**
     * @see Action#run()
     */
    public void run(){
        System.out.println(welcomeMessage);
        printItems();
        Item choosenItem = chooseItem();
        if (choosenItem == null) {
            System.out.println("Your valuables won't do you much good in the grave.");
            return;
        }
        System.out.println(confirmMessage);
        System.out.println("Cost : "+ choosenItem.getCost());
        int choice = ChoiceControl.inputControl(0,1,"Buy this "+ choosenItem.getName() + " ? : 1 , Cancel : 0");
        switch (choice) {
            case 0 :
            break;
            case 1 :
            Buy(choosenItem);
            break;
        }
        System.out.println(goodbyeMessage);
    }

    /**
	 * Display the available Item in String format
	 * @return the available Item in String format
	 */
    public String printItems(){
        String result = "";
        result +="=====Items=====\n";
        for (int index = 1; index<=itemList.length;index++) {
            result += (index +" : "+ itemList[index-1].getName() +"\n");
        }
        result +="===============\n 0 : Cancel";
        return result;
    }

    /**
     * Get a Item that the player will chose
     * @return the choosen Item
     */
    public Item chooseItem(){
        int output = ChoiceControl.inputControl( 0, this.itemList.length,  printItems());
        if(output == 0) return null;
        return this.itemList[output-1];
    }

    
	/**
	 * Remove the Player's Resource and add the item to his inventory
	 * @param item the item to buy
	 */
    public void Buy(Item item){
        if(!canBuyItem(item)) System.out.println(errorMessage);
        System.out.println(buyMessage);
        HashMap<Resource,Integer> cost = item.getCost();
        for (Resource element : cost.keySet()) {
            this.player.removeResources(element, cost.get(element));
        }
        this.player.addItem(item);
    }

    /**
     * check if there's a missing ressource or a missing quantity
     * @param item the choosen item
     * @return if the player can buy the item
     */
    public boolean canBuyItem(Item item){
        HashMap<Resource,Integer> playerResources = this.player.getResources();
        HashMap<Resource,Integer> cost = item.getCost();
        for (Resource element : cost.keySet()) {
            if(!playerResources.containsKey(element)) return false;  //Missing resource
            if(playerResources.get(element) < cost.get(element)) return false; //Not enough ressource
        }
        return true;
    }
}
