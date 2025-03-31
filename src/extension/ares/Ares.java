package extension.ares;

import core.Player;
import assets.action.Action;
import assets.action.BuyAction;
import core.Game;
import extension.Extension;
import extension.ares.objectives.Objective;
import utils.ChoiceControl;

import java.util.ArrayList;

// TODO : Remove comments after Action is merged
public class Ares extends Extension {

	Objective[] objList;
	Action[] actionList;

	/**
	 * constructor for Ares
	 * @param game the game to attach
	 */
	public Ares (Game game) {
		super(game);
		this.objList = new Objective[game.playerList.length];
	}

	/**
	 * @see Extension#playTurn()
	 */
	@Override
	public void playTurn() {
		System.out.println("Choose an action:");

		int currentPlayer = game.getCurrentTurn();

		System.out.println("\n==== Player turn : " + game.playerList[currentPlayer].getName() + " ====\n");

		// getting available actions for the player
		ArrayList<Action> availableActions = getAvailableActionsForPlayer(currentPlayer);

		// show menu
		for (int i = 0; i < availableActions.size(); i++) {
			System.out.println(i + " - " + availableActions.get(i).getClass().getSimpleName());
		}

		// user's choice
		int choice = ChoiceControl.inputControl(0, actionList.length - 1, "Choose your action : ");
		actionList[choice].run();

		// checking the objective
		objectiveDone(game.getCurrentTurn());

		// next round
		nextTurn();
	}

	/**
	 * return possible actions for the current player
	 */
	private ArrayList<Action> getAvailableActionsForPlayer(int playerId) {
		Player player = game.playerList[playerId];
		ArrayList<Action> actions = new ArrayList<>();

		actions.add(new BuyAction(player));
		actions.add(new BuildArmyAction(player));
		actions.add(new AttackAction(player));
		actions.add(new ReplaceWithCampAction(player));
		actions.add(new TradeWithPort(player));
		actions.add(new UpgradeAction(player));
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
