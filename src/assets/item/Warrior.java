package assets.item;

import java.util.HashMap;

import assets.Resource;

public class Warrior extends Item {

	private static String name = "Warrior";
	private static HashMap<Resource,Integer> cost  = new HashMap<Resource,Integer>() {{
		put(Resource.ORES, 1);
		put(Resource.SHEEP, 2);
		put(Resource.WHEAT, 2);
	}};


	public Warrior() {
		super(name, cost);
	}
}