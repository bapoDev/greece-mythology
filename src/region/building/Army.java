package region.building;

import core.Player;
import assets.Resource;

import java.util.HashMap;
import java.util.Map;

/**
 * Class representing an Army in Ares
 */
public class Army extends Building {
	int warriors;

	public Army(Player owner) {
		super("Army", new HashMap<>() {{
			put(Resource.WOOD, 1);
			put(Resource.SHEEP, 1);
			put(Resource.WHEAT, 1);
		}}, owner);
		this.warriors = 1;
	}

	@Override
	public HashMap<Resource, Integer> getUpgradeCost() {
		HashMap<Resource, Integer> res = new HashMap<>();
		res.put(Resource.WOOD, 2);
		res.put(Resource.ORES, 3);
		return res;
	}

	/**
	 * @return the production of the building
	 * @see Building#produce()
	 */
	@Override
	public HashMap<Resource, Integer> produce() {
		return new HashMap<>();
	}

	/**
	 * @return the map icon
	 * @see Building#toMapIcon()
	 */
	public String toMapIcon() {
		return "A";
	}

	public void addWarriors(int amount) {
		warriors += amount;
	}

	public void removeWarriors(int amount) {
		warriors -= amount;
	}
}
