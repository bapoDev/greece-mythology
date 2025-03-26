package assets.action;

import core.Player;
import utils.ChoiceControl;

import java.util.ArrayList;
import java.util.HashMap;

import assets.Resource;
import assets.item.*;

public class UseItem extends Action{

    private ArrayList<Item> playerInventory;

    public UseItem(Player player){
        super(player);
        this.playerInventory = this.player.getInventory();
    }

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
    
    public String printInventory(){
        String result = "";
        result +="=====Inventory=====\n";
        for (int index = 0; index<this.playerInventory.size();index++) {
            result += (index +" : "+ this.playerInventory.get(index).getName() +"\n");
        }
        result +="===============\n";
        return result;
    }


    public Item chooseItem(){
        int output = ChoiceControl.inputControl( 0, this.playerInventory.size()-1,  printInventory());
        return this.playerInventory.get(output);
    }

    //TODO : how do we use the item ?
    public void Use(Item item){
        
        this.player.removeItem(item);
    }
}
