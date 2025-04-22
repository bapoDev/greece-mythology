package assets.item;

import java.util.HashMap;

import assets.Resource;

public class Warrior extends Item {

	private static final String name = "Warrior";
	private static final HashMap<Resource,Integer> cost  = new HashMap<Resource,Integer>() {{
		put(Resource.ORES, 1);
		put(Resource.SHEEP, 2);
		put(Resource.WHEAT, 2);
	}};

	/**
	 * constructor for Warrior
	 */
	public Warrior() {
		super(name, cost);
	}

	/**
	 * do nothing (used in action)
	 */
	@Override
	public void use() {
		return;
	}
}