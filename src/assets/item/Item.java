package assets.item;

import java.util.HashMap;
import assets.Resource;

/**
 * class for Item
 */
public abstract class Item {
	// the name of the item
	private final String name;
	// the description of the item
	protected String description = "Dev text, Placeholder";
	// the cost of the item
	protected HashMap<Resource, Integer> cost;

	/**
	 * constructor for Item
	 * @param pName the name of the item
	 * @param pCost the cost of the item
	 */
	public Item(String pName,HashMap<Resource, Integer>pCost){
		this.name = pName;
		this.cost = pCost;
	}

	/**
	 * returns the Item name
	 * @return the item name
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * returns the cost of the item
	 * @return the cost of the item
	 */
	public HashMap<Resource, Integer> getCost() {
		return this.cost;
	}

	/**
	 * uses the item, dependent on the item
	 */
	public abstract void use();
}
