import assets.Resource;
import assets.action.*;
import core.Game;
import core.Player;
import region.Map;
import region.building.Army;
import region.building.Building;

/**
 * class for Livrable 3 Ares
 */
public class Livrable3Ares {
	/**
	 * entry-point for Livrable 3 Ares
	 * @param args the cmdline args
	 */
	public static void main(String[] args) {
		Game game = new Game(10,10, new Player[]{new Player(1, "Flying Whale")});
		if (args.length != 2) {
			throw new IllegalArgumentException("Wrong number of arguments, expected 1. Usage : \n java -jar Livrable2.jar <size_of_map>");
		} else if (Integer.parseInt(args[0]) < 10) {
			throw new IllegalArgumentException("The map should be equal or bigger than 10.");
		}

		Player p1 = new Player(0, "Flying Whale");
		p1.addResources(Resource.WOOD, 10);
		p1.addResources(Resource.ORES, 10);
		p1.addResources(Resource.SHEEP, 10);
		p1.addResources(Resource.WHEAT, 10);


		Map map = new Map(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
		map.generate();
		map.printMap();

		p1.addAction(new BuildAction(p1, map, game));
		p1.addAction(new UpgradeAction(p1, map));
		p1.addAction(new TradeAction(p1));
		p1.addAction(new TradeWithPort(p1));
		p1.addAction(new BuyAction(p1, game));

		p1.getRes();
		p1.getAction(0).run();
		p1.getRes();
		/*
		 * lack of time to do it properly
		 */
		for (Building building : p1.getBuildingList()) {
			if (building instanceof Army) {
				((Army) building).addWarriors(4);
				System.out.println("Added 4 warriors to the army.");
				break;
			}
		}
		p1.getRes();
		p1.getAction(4).run();
		p1.getRes();
		p1.getAction(0).run();
		p1.getRes();
		p1.getAction(2).run();
		p1.getRes();
		p1.getAction(4).run();
		p1.getRes();

		map.printMap();

	}
}
