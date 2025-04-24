package region.building;

import assets.Resource;
import core.Player;

import java.util.HashMap;

/**
 * Class representing a Port in Ares and Demeter
 */
public class Port extends Building {

	/**
	 * constructor for Port
	 *
	 * @param owner the owner of the building
	 */
	public Port(Player owner) {
		super("Port", new HashMap<>() {{
			put(Resource.WOOD, 1);
			put(Resource.SHEEP, 2);
		}}, owner, 0);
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
		return "P";
	}
}
