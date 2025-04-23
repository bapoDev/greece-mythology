package assets.action;

import assets.Resource;
import core.Player;
import region.Map;

import java.util.Scanner;

public class TrainWarriorAction extends Action {


	/**
	 * the constructor of a action
	 *
	 * @param pPlayer The player that perform the action
	 */
	public TrainWarriorAction(Player pPlayer, Map map) {
		super(pPlayer);
	}

	@Override
	public void run() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("How many warriors do you want to buy ? (Cost : 2 Wheat, 1 Ore, 2 Sheep)");
		int numberOfWarriors = scanner.nextInt();
		if (player.getResources().get(Resource.SHEEP) >= numberOfWarriors * 2 && player.getResources().get(Resource.ORES) >= numberOfWarriors && player.getResources().get(Resource.WHEAT) >= numberOfWarriors * 2) {
			player.addWarriors(numberOfWarriors);
			player.removeResources(Resource.SHEEP, 2*numberOfWarriors);
			player.removeResources(Resource.ORES, 1*numberOfWarriors);
			player.removeResources(Resource.WHEAT, 2*numberOfWarriors);
		} else {
			System.out.println("Nu-uh you don't have enough resources for that...");
		}
	}
}
