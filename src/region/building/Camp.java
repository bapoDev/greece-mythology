package region.building;

import core.Player;
import assets.Resource;

import java.util.HashMap;

/**
 * Class representing a Camp in Ares
 */
public class Camp extends Building {

	/**
	 * constructor for Camp
	 *
	 * @param owner the owner of the building
	 */
	public Camp(Player owner) {
		super("Camp", new HashMap<>() {{
			put(Resource.WOOD, 2);
			put(Resource.ORES, 3);
		}}, owner, 0);
		this.warriors = 15;
	}

	/**
	 * @return the upgrade cost
	 * @see Building#getUpgradeCost()
	 */
	@Override
	public HashMap<Resource, Integer> getUpgradeCost() {
		return null;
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
		return "C";
	}
}
