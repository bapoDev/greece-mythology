package region.building;

import assets.Resource;
import core.Player;

import java.util.HashMap;

/**
 * Class representing a Farm in Demeter
 */
public class Farm extends Building {

	/**
	 * constructor for Farm
	 * @param owner the owner of the building
	 */
	public Farm(Player owner) {
		super("Farm", new HashMap<>() {{
			put(Resource.WOOD, 1);
			put(Resource.ORES, 1);
		}}, owner, 1);
	}

	/**
	 * @see Building#produce()
	 * @return the production of the building
	 */
	@Override
	public HashMap<Resource, Integer> produce() {
		HashMap<Resource, Integer> production = new HashMap<>();
		production.put(tile.getBiome().resource, 1);
		return production;
	}

	/**
	 * @see Building#canBeUpgraded()
	 */
	@Override
	public boolean canBeUpgraded() {
		return true;
	}

	/**
	 * @see Building#toMapIcon()
	 * @return the map icon
	 */
	public String toMapIcon() {
		return "F";
	}

	/**
	 * @see Building#getUpgradeCost()
	 * @return the upgrade cost
	 */
	@Override
	public HashMap<Resource, Integer> getUpgradeCost() {
		HashMap<Resource, Integer> res = new HashMap<>();
		res.put(Resource.WOOD, 2);
		res.put(Resource.WHEAT, 1);
		res.put(Resource.SHEEP, 1);
		return res;
	}

}
