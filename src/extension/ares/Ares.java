package extension.ares;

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
import utils.ChoiceControl;

import java.util.ArrayList;

public class Ares extends Extension {

	Objective[] objList;
	private Map map;

	/**
	 * constructor for Ares
	 * @param game the game to attach
	 */
	public Ares (Game game, Map map) {
		super(game);
		this.objList = new Objective[3];
		this.objList[0] = new ArmyObj();
		this.objList[1] = new Conquer();
		this.objList[2] = new Invade();

		this.map = map;

		game.setIsPlaying(true);
	}

	/**
	 * @see Extension#playTurn()
	 */
	@Override
	public void playTurn() {
		System.out.println("Choose an action:");

		int currentPlayer = game.getCurrentTurn();

		System.out.println("\n==== Player turn : " + game.playerList[currentPlayer].getName() + " ====\n");
		System.out.println("\n==== Available Resources : " + game.playerList[currentPlayer].getRes() + " ====\n");

		// getting available actions for the player
		ArrayList<Action> availableActions = getAvailableActionsForPlayer(currentPlayer);

		// show menu
		for (int i = 0; i < availableActions.size(); i++) {
			System.out.println(i + " - " + availableActions.get(i).getClass().getSimpleName());
		}

		// user's choice
		int choice = ChoiceControl.inputControl(0, availableActions.size() - 1, "Choose your action : ");
		availableActions.get(choice).run();

		// checking the objective
		objectiveDone(game.getCurrentTurn());

	}

	/**
	 * return possible actions for the current player
	 */
	private ArrayList<Action> getAvailableActionsForPlayer(int playerId) {
		Player player = game.playerList[playerId];
		ArrayList<Action> actions = new ArrayList<>();

		actions.add(new BuyAction(player, game));
		actions.add(new BuildAction(player, map, game));
		actions.add(new AttackAction(player, game));
		actions.add(new UpgradeAction(player, map));
		actions.add(new TradeAction(player));
		actions.add(new UseItem(player));

		return actions;
	}

	/**
	 * Unique to Ares
	 * checks if the given player has completed their objective
	 * @param playerId the player id (the index in the playerList)
	 */
	private void objectiveDone(int playerId) {
		if (objList[playerId].isDone()) {
			game.endGame(game.playerList[playerId]);
		}
	}

	/**
	 * switches the turn, will get some more logic, for deliverable 4
	 */
	private void nextTurn() {
		game.setCurrentTurn(game.getCurrentTurn()+1);
	}


}
