package extension;

import assets.Resource;
import core.Game;
import core.Player;
import region.Map;
import region.building.Building;
import utils.ChoiceControl;
import assets.action.*;

import java.util.ArrayList;

/**
 * class for Demeter
 */
public class Demeter extends Extension {

	private final Map map;

	/**
	 * the constructor for Demeter
	 * @param game the game object
	 * @param map the map
	 */
	public Demeter(Game game, Map map) {
		super(game);
		this.map = map;
	}

	/**
	 * @see Extension#playTurn()
	 */
	@Override
	public void playTurn() {
		System.out.println("Choose an action:");

		Player currentPlayer = game.playerList[game.getCurrentTurn()];

		System.out.println("\n==== Player turn : " + currentPlayer.getName() + "(score: " +currentPlayer.getScore() +") ====\n");
		System.out.println("\n==== Available Resources : " + currentPlayer.getRes() + " ====\n");

		// getting available actions for the player
		ArrayList<Action> availableActions = getAvailableActionsForPlayer(game.getCurrentTurn());

		// show menu
		for (int i = 0; i < availableActions.size(); i++) {
			System.out.println(i + " - " + availableActions.get(i).getClass().getSimpleName());
		}

		// user's choice
		int choice = ChoiceControl.inputControl(0, availableActions.size() - 1, "Choose your action : ");
		availableActions.get(choice).run();
		countPoints(game.getCurrentTurn());


		// checking the objective
		if(checkVictory(game.getCurrentTurn()))
			game.endGame(currentPlayer);
	}

	/**
	 * return possible actions for the current player
	 */
	private ArrayList<Action> getAvailableActionsForPlayer(int playerId) {
		Player player = game.playerList[playerId];
		ArrayList<Action> actions = new ArrayList<>();

		if (game.getTotalTurn() >= 2*game.playerList.length ) {
			actions.add(new BuyAction(player, game));
			actions.add(new BuildAction(player, map, game));
			actions.add(new AttackAction(player, game));
			actions.add(new UpgradeAction(player, map));
			actions.add(new TradeAction(player));
			actions.add(new TradeWithPort(player));
			actions.add(new UseItem(player));
		} else {
			actions.add(new DemeterBaseAction(player, map, game));
		}

		return actions;
	}

	/**
	 * counts the points for the current player
	 * @param pID the ID of the player
	 */
	private void countPoints(int pID) {
		int conqueredIslands = 0;
		int buildingPoints = 0;
		for (int x = 0; x < game.map.length; x++) {
			for (int y = 0; y < game.map.width; y++) {
				Building thisBuilding = game.map.getTile(x, y).getBuilding();
				if (thisBuilding != null && thisBuilding.getOwner() == game.playerList[pID]) {
					buildingPoints += thisBuilding.points;
					for (Resource res : thisBuilding.produce().keySet()) {
						thisBuilding.getOwner().addResources(res, thisBuilding.produce().get(res));
					}
				}
			}
		}
		game.playerList[pID].setScore(conqueredIslands+buildingPoints);
	}

	/**
	 * Win condition: 12 points or more
	 */
	public boolean checkVictory(int pID) {
		return game.playerList[pID].getScore() >= 12;
	}
}
