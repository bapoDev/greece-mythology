package assets.action;

import utils.*;
import core.Player;
import core.Game;
import java.util.HashMap;

import assets.*;
import assets.item.*;

public class BuyAction extends Action {
    // the item list that can be sold
    private final Item[] itemList;

	/**
	 * Build a object "BuyAction"
	 * @param pPlayer The player that performs the action
	 * @param game the game
	 */
    public BuyAction(Player pPlayer, Game game) {
        super(pPlayer);
        itemList = new Item[]{new Thief(), new PhantomDagger(pPlayer, game)};
    }

    /**
     * @see Action#run()
     */
    public void run(){
		// the messages of the shop
		String welcomeMessage = "Got a selection of good things on sale, stranger!";
		System.out.println(welcomeMessage);
        printItems();
        Item choosenItem = chooseItem();
        if (choosenItem == null) {
            System.out.println("Your valuables won't do you much good in the grave.");
            return;
        }
		String confirmMessage = "Not my place to say, really, but sometimes things are more interesting if you keep a level playing field, don't you find?";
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
		String goodbyeMessage = "Come back anytime.";
		System.out.println(goodbyeMessage);
    }

    /**
	 * Display the available Item in String format
	 * @return the available Item in String format
	 */
    public String printItems(){
        StringBuilder result = new StringBuilder();
        result.append("=====Items=====\n");
        for (int index = 1; index<=itemList.length;index++) {
            result.append(index).append(" : ").append(itemList[index - 1].getName()).append("\n");
        }
        result.append("===============\n 0 : Cancel");
        return result.toString();
    }

    /**
     * Get an Item that the player will choose
     * @return the chosen Item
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
		String errorMessage = "Not enough cash, stranger!";
		if(!canBuyItem(item)) System.out.println(errorMessage);
		String buyMessage = "*laughs* Thank you! ";
		System.out.println(buyMessage);
        HashMap<Resource,Integer> cost = item.getCost();
        for (Resource element : cost.keySet()) {
            this.player.removeResources(element, cost.get(element));
        }
        this.player.addItem(item);
    }

    /**
     * check if there's a missing resource or a missing quantity
     * @param item the chosen item
     * @return if the player can buy the item
     */
    public boolean canBuyItem(Item item){
        HashMap<Resource,Integer> playerResources = this.player.getResources();
        HashMap<Resource,Integer> cost = item.getCost();
        for (Resource element : cost.keySet()) {
            if(!playerResources.containsKey(element)) return false;  //Missing resource
            if(playerResources.get(element) < cost.get(element)) return false; //Not enough resources
        }
        return true;
    }
}
