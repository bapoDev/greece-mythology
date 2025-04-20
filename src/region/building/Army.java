package region.building;

import core.Player;
import assets.Resource;

import java.util.HashMap;
import java.util.Map;

/**
 * Class representing an Army in Ares
 */
public class Army extends Building {

	public final int points = 0;
	int warriors;

	/**
	 * constructor for Army
	 * @param owner the owner of the building
	 */
	public Army(Player owner) {
		super("Army", new HashMap<>() {{
			put(Resource.WOOD, 1);
			put(Resource.SHEEP, 1);
			put(Resource.WHEAT, 1);
		}}, owner);
		this.warriors = 1;
	}

	/**
	 * @see Building#getUpgradeCost()
	 * @return the upgrade cost
	 */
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

	/**
	 * add warriors to the Army
	 * @param amount the number of warriors to add
	 */
	public void addWarriors(int amount) {
		warriors += amount;
	}

	/**
	 * removes warriors from the army
	 * @param amount the number of warriors to remove
	 */
	public void removeWarriors(int amount) {
		warriors -= amount;
	}
}
