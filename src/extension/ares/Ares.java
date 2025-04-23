package extension.ares;

import assets.Resource;
import core.Player;
import assets.action.Action;
import assets.action.*;
import core.Game;
import extension.Extension;
import extension.ares.objectives.ArmyObj;
import extension.ares.objectives.Conquer;
import extension.ares.objectives.Invade;
import extension.ares.objectives.Objective;
import region.Map;
import region.building.Army;
import region.building.Building;
import region.building.Camp;
import utils.ChoiceControl;

import java.util.ArrayList;

public class Ares extends Extension {

	private Objective[] objList;
	private Map map;

	/**
	 * constructor for Ares
	 * @param game the game to attach
	 */
	public Ares (Game game, Map map) {
		super(game);
		this.objList = new Objective[3];
		this.objList[0] = new ArmyObj(game);
		this.objList[1] = new Conquer(game);
		this.objList[2] = new Invade(game);

		this.map = map;
		for (Player p : game.playerList) {
			p.addWarriors(30);
		}

		game.setIsPlaying(true);
	}

	/**
	 * @see Extension#playTurn()
	 */
	@Override
	public void playTurn() {
		System.out.println("Choose an action:");

		Player currentPlayer = game.playerList[game.getCurrentTurn()];

		System.out.println("==== Player turn : " + currentPlayer.getName() + " ====");
		System.out.println("==== Number of warriors : " + currentPlayer.getWarriors() + " ====");
		System.out.println("==== Available Resources : " + currentPlayer.getRes() + " ====");

		// getting available actions for the player
		ArrayList<Action> availableActions = getAvailableActionsForPlayer(game.getCurrentTurn());

		// show menu
		for (int i = 0; i < availableActions.size(); i++) {
			System.out.println(i + " - " + availableActions.get(i).getClass().getSimpleName());
		}

		// user's choice
		int choice = ChoiceControl.inputControl(0, availableActions.size() - 1, "Choose your action : ");
		availableActions.get(choice).run();
		checkMap(game.getCurrentTurn());

		// checking the objective
		objectiveDone(game.getCurrentTurn());

	}

	/**
	 * return possible actions for the current player
	 */
	private ArrayList<Action> getAvailableActionsForPlayer(int playerId) {
		Player player = game.playerList[playerId];
		ArrayList<Action> actions = new ArrayList<>();

		if (game.getTotalTurn() >= 2*game.playerList.length) {
			actions.add(new BuyAction(player, game));
			actions.add(new BuildAction(player, map, game));
			actions.add(new AttackAction(player, game));
			actions.add(new UpgradeAction(player, map));
			actions.add(new TradeAction(player));
			actions.add(new UseItem(player));
			actions.add(new TrainWarriorAction(player, map));
			actions.add(new SkipTurn(player));
		} else {
			actions.add(new AresBaseAction(player, map, game));
		}

		return actions;
	}

	/**
	 * Unique to Ares
	 * checks if the given player has completed their objective
	 * @param playerId the player id (the index in the playerList)
	 */
	private void objectiveDone(int playerId) {
		Player player = game.playerList[playerId];
		if (objList[playerId].isDone(player)) {
			game.endGame(player);
		}
	}

	private void checkMap(int pID) {
		for (int x = 0; x < map.length; x++) {
			for (int y = 0; y < map.width; y++) {
				Building buil = map.getTile(x, y).getBuilding();
				if (buil instanceof Army || buil instanceof Camp) {
					if (buil.getWarriors() <= 0) {
						map.getTile(x, y).setBuilding(null);
						game.playerList[game.getCurrentTurn()].removeBuilding(buil);
					}
				}
				if (buil != null && buil.getOwner() == game.playerList[pID]) {
					for (Resource res : buil.produce().keySet()) {
						buil.getOwner().addResources(res, buil.produce().get(res));
					}
				}
			}
		}
	}
}
