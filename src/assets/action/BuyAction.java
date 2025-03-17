package assets.action;

import java.util.HashMap;

import assets.*;
import assets.item.*;
import java.util.Scanner;

public class BuyAction extends Action {
    private Item item;

    private String confirmMessage = "Not my place to say, really, but sometimes things are more interesting if you keep a level playing field, don't you find?";
    private String errorMessage = "Not enough cash, stranger!";
    private String buyMessage = "*laughs* Thank you! ";
    private String goodbyeMessage = "Come back anytime.";

    public BuyAction(Player pPlayer,Item pItem) {
        super(pPlayer);
        this.item = pItem;
    }

    public void run(){
        System.out.println(confirmMessage);
        Scanner scanner = new Scanner(System.in);
        int choice = inputControl(scanner);
        switch (choice) {
            case 0 :
            break;
            case 1 :
            Buy();
            break;
        }
        System.out.println(goodbyeMessage);
    }

    public void Buy(){
        if(!canBuyItem()) System.out.println(errorMessage);
        System.out.println(buyMessage);
        HashMap<Resource,Integer> cost = this.item.getCost();
        for (Resource element : cost.keySet()) {
            this.player.removeResources(element, cost.get(element));
        }
    }

    /**
     * check if there's a missing ressource or a missing quantity
     * @return if the player can buy the item
     */
    public boolean canBuyItem(){
        HashMap<Resource,Integer> inventory = this.player.getInventory();
        HashMap<Resource,Integer> cost = this.item.getCost();
        for (Resource element : cost.keySet()) {
            if(!inventory.containsKey(element)) return false;  //Missing resource
            if(inventory.get(element) < cost.get(element)) return false; //Not enough ressource
        }
        return true;
    }

        /**
     * Control the user input to make sure it's a valid choice
     * @param scanner the scanner to use
     * @return the choice of the user
     */
    private int inputControl(Scanner scanner){
        int choice =0;
        System.out.println("Buy this "+ this.item.getName() + " ? : 1 , Cancel : 0");
        if(scanner.hasNextInt()){
            choice = scanner.nextInt();
        }else{
            scanner.next();
        }
        while(choice < 0 || choice > 1 ) {
            System.out.println("The chosen number is invalid.");
            System.out.println("Buy this "+ this.item.getName() + " ? : 1 , Cancel : 0");
            if(scanner.hasNextInt()){
                choice = scanner.nextInt();
            }else{
                scanner.next();
            }
        }
        return choice;
    }
}
