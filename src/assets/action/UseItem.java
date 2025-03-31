package assets.action;

import core.Player;
import utils.ChoiceControl;

import java.util.ArrayList;
import assets.item.*;

public class UseItem extends Action{

    private ArrayList<Item> playerInventory;

    /**
     * Build a object Action "UseItem" 
     * @param player The player that perform the action
     */
    public UseItem(Player player){
        super(player);
        this.playerInventory = this.player.getInventory();
    }

    /**
     * @see Action#run()
     */
    public void run(){
        printInventory();
        Item choosenItem = chooseItem();
        int choice = ChoiceControl.inputControl(0,1,"Buy this "+ choosenItem.getName() + " ? : 1 , Cancel : 0");
        switch (choice) {
            case 0 :
            break;
            case 1 :
            Use(choosenItem);
            break;
        }
    }
    
    /**
     * Display the Inventory in a String format
     * @return the Inventory in a String format
     */
    public String printInventory(){
        String result = "";
        result +="=====Inventory=====\n";
        for (int index = 0; index<this.playerInventory.size();index++) {
            result += (index +" : "+ this.playerInventory.get(index).getName() +"\n");
        }
        result +="===============\n";
        return result;
    }


    /**
     * Get a Item that the player will chose
     * @return the choosen Item
     */
    public Item chooseItem(){
        int output = ChoiceControl.inputControl( 0, this.playerInventory.size()-1,  printInventory());
        return this.playerInventory.get(output);
    }

    /**
     * Use the Item
     * @param item the item that will be used
     */
    //TODO : how do we use the item ?
    public void Use(Item item){
        
        this.player.removeItem(item);
    }
}
