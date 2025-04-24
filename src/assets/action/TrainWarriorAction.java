package assets.action;

import assets.Resource;
import core.Player;

import java.util.Scanner;

/**
 * class for TrainWarriorAction
 */
public class TrainWarriorAction extends Action {

	/**
	 * the constructor of an action
	 *
	 * @param pPlayer The player that performs the action
	 */
	public TrainWarriorAction(Player pPlayer) {
		super(pPlayer);
	}

	/**
	 * @see Action#run()
	 */
	@Override
	public void run() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("How many pack of 5 warriors do you want to buy ? (Cost : 2 Wheat, 1 Ore, 2 Sheep for 5)");
		int numberOfWarriors = scanner.nextInt();
		if (player.getResources().get(Resource.SHEEP) >= numberOfWarriors * 2 && player.getResources().get(Resource.ORES) >= numberOfWarriors && player.getResources().get(Resource.WHEAT) >= numberOfWarriors * 2) {
			player.addWarriors(numberOfWarriors*5);
			player.removeResources(Resource.SHEEP, 2*numberOfWarriors);
			player.removeResources(Resource.ORES, numberOfWarriors);
			player.removeResources(Resource.WHEAT, 2*numberOfWarriors);
		} else {
			System.out.println("Nu-uh you don't have enough resources for that...");
		}
	}
}
