package assets.item;

import java.util.HashMap;
import assets.Resource;

public abstract class Item {
	private String name;
	protected String description = "Dev text, Placeholder";
	protected HashMap<Resource, Integer> cost;

	public Item(String pName,HashMap<Resource, Integer>pCost){
		this.name = pName;
		this.cost = pCost;
	}

	public String getName() {
		return this.name;
	}

	public HashMap<Resource, Integer> getCost() {
		return this.cost;
	}
}
