package assets.action;

import core.Player;
import utils.ChoiceControl;

import java.util.ArrayList;
import assets.item.*;

/**
 * class for UseItem
 */
public class UseItem extends Action{

	// the player's inventory
	private final ArrayList<Item> playerInventory;

	/**
	 * Build an object Action "UseItem"
	 * @param player The player that performs the action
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
		StringBuilder result = new StringBuilder();
		result.append("=====Inventory=====\n");
		for (int index = 0; index<this.playerInventory.size();index++) {
			result.append(index).append(" : ").append(this.playerInventory.get(index).getName()).append("\n");
		}
		result.append("===============\n");
		return result.toString();
	}


	/**
	 * Get an Item that the player will choose
	 * @return the chosen Item
	 */
	public Item chooseItem(){
		int output = ChoiceControl.inputControl( 0, this.playerInventory.size()-1,  printInventory());
		return this.playerInventory.get(output);
	}

	/**
	 * Use the Item
	 * @param item the item that will be used
	 */
	public void Use(Item item){
		item.use();
		this.player.removeItem(item);
	}
}
