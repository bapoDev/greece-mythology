package assets.action;

import core.Game;
import core.Player;
import region.Tile;
import region.building.Army;
import region.building.Camp;
import region.building.Port;

import static utils.ChoiceControl.inputControl;
import static utils.Dice.rollDice;

/**
 * class for AttackAction
 */
public class AttackAction extends Action{

	// the game
    Game game;

    /**
	 * Builds an object "AttackAction"
	 * @param player The player that performs the action
	 * @param game the game
	 */
    public AttackAction(Player player, Game game){
        super(player);
		this.game = game;
    }

	/**
	 * @see Action#run()
	 */
    public void run(){
		Tile[] attackLocation = chooseLocation();
		if (attackLocation != null) {
			battle(player, attackLocation);
		}
    }

	/**
	 * manages the player's input for the attack location
	 * @return the tiles of the attacker and victim
	 */
	private Tile[] chooseLocation() {
		Tile[] res = new Tile[2];
		System.out.println("Which Army do you want to use ?");
		int choiceX = inputControl(0, game.map.length - 1, "X position");
		int choiceY = inputControl(0, game.map.width - 1, "Y position");
		Tile chosenTile = game.map.getTile(choiceX, choiceY);
		if (chosenTile.getBuilding() instanceof Army || chosenTile.getBuilding() instanceof Camp)
			res[0] = game.map.getTile(choiceX, choiceY);
		else {
			System.out.println("This is not an army or camp.");
			return null;
		}
		System.out.println("Which tile do you want to attack ? (Army or Camp)");
		choiceX = inputControl(0, game.map.length - 1, "X position");
		choiceY = inputControl(0, game.map.width - 1, "Y position");
		chosenTile = game.map.getTile(choiceX, choiceY);
		if ((chosenTile.getBuilding() != null && !(chosenTile.getBuilding() instanceof Port)) && player.getHasPort() || game.map.islandMap[choiceX][choiceY] == player.getBaseIsland())
			res[1] = game.map.getTile(choiceX, choiceY);
		else {
			System.out.println("You can't attack this Tile because you either don't have a port or are not attacking a building.");
			return null;
		}
		return res;
	}

	/**
	 * performs the battle
	 * @param player the attacker
	 * @param loca the locations where and to the attack are being performed
	 */
	public void battle(Player player, Tile[] loca){
		if (loca[0].getBuilding() == null || loca[1].getBuilding() == null) return;

		int player1AttackPower = 0;
		int player2AttackPower = 0;

		for (int i = 1; i <= loca[0].getBuilding().getWarriors(); i++) {
			player1AttackPower += rollDice(6);
		}
		for (int j = 1; j <= loca[1].getBuilding().getWarriors(); j++) {
			player2AttackPower += rollDice(6);
		}

		if (player1AttackPower > player2AttackPower) {
			System.out.printf("%s won the battle ! (%d vs %d)", player.getName(), player1AttackPower, player2AttackPower);
			loca[1].getBuilding().removeWarriors(5);
		} else {
			System.out.printf("%s won the battle ! (%d vs %d)", loca[1].getBuilding().getOwner().getName(), player1AttackPower, player2AttackPower);
			loca[0].getBuilding().removeWarriors(5);
		}
    }

    
}
