package assets.action;

import utils.*;

import java.util.ArrayList;
import java.util.HashMap;

import assets.*;
import assets.item.*;
import java.util.Scanner;

public class BuyAction extends Action {
    private Item[] itemList = { new Thief()};

    private String wellcomeMessage = "Got a selection of good things on sale, stranger!";
    private String confirmMessage = "Not my place to say, really, but sometimes things are more interesting if you keep a level playing field, don't you find?";
    private String errorMessage = "Not enough cash, stranger!";
    private String buyMessage = "*laughs* Thank you! ";
    private String goodbyeMessage = "Come back anytime.";
    private Scanner scanner = new Scanner(System.in);

    public BuyAction(Player pPlayer) {
        super(pPlayer);
    }

    public void run(){
        System.out.println(wellcomeMessage);
        printItems();
        Item choosenItem = chooseItem(scanner);
        System.out.println(confirmMessage);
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

    public String printItems(){
        String result = "";
        result +="=====Items=====\n";
        for (int index = 0; index<itemList.length;index++) {
            result += (index +" : "+ itemList[index].getName() +"\n");
        }
        result +="===============\n";
        return result;
    }

    public Item chooseItem(Scanner scanner){
        int output = ChoiceControl.inputControl( 0, this.itemList.length-1,  printItems());
        return this.itemList[output];
    }

    public void Buy(Item item){
        if(!canBuyItem(item)) System.out.println(errorMessage);
        System.out.println(buyMessage);
        HashMap<Resource,Integer> cost = item.getCost();
        for (Resource element : cost.keySet()) {
            this.player.removeResources(element, cost.get(element));
        }
    }

    /**
     * check if there's a missing ressource or a missing quantity
     * @param item the choosen item
     * @return if the player can buy the item
     */
    public boolean canBuyItem(Item item){
        HashMap<Resource,Integer> inventory = this.player.getInventory();
        HashMap<Resource,Integer> cost = item.getCost();
        for (Resource element : cost.keySet()) {
            if(!inventory.containsKey(element)) return false;  //Missing resource
            if(inventory.get(element) < cost.get(element)) return false; //Not enough ressource
        }
        return true;
    }
}
