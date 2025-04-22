package assets.action;

import core.Game;
import core.Player;
import region.Tile;
import region.building.Army;
import region.building.Camp;

import static utils.ChoiceControl.inputControl;
import static utils.Dice.rollDice;

public class AttackAction extends Action{

    Game game;
    /**
	 * Build an object "AttackAction"
	 * @param player The player that performs the action
	 */
    public AttackAction(Player player, Game game){
        super(player);
		this.game = game;
    }

    public void run(){
		Player victim = chooseVictim();
		Tile[] attackLocation = chooseLocation(victim);

		battle(player, victim, attackLocation);
    }

	private Player chooseVictim() {
		int pID = inputControl(0, game.playerList.length, "Who do you want to attack ?");
		return game.playerList[pID];
	}

	private Tile[] chooseLocation(Player victim) {
		Tile[] res = new Tile[2];
		System.out.println("Which Army do you want to use ?");
		int choiceX = inputControl(0, game.map.length - 1, "X position");
		int choiceY = inputControl(0, game.map.width - 1, "Y position");
		Tile chosenTile = game.map.getTile(choiceX, choiceY);
		if (chosenTile.getBuilding() instanceof Army || chosenTile.getBuilding() instanceof Camp)
			res[0] = game.map.getTile(choiceX, choiceY);
		System.out.println("Which tile do you want to attack ? (Army or Camp)");
		choiceX = inputControl(0, game.map.length - 1, "X position");
		choiceY = inputControl(0, game.map.width - 1, "Y position");
		chosenTile = game.map.getTile(choiceX, choiceY);
		if (chosenTile.getBuilding() instanceof Army || chosenTile.getBuilding() instanceof Camp)
			res[1] = game.map.getTile(choiceX, choiceY);
		return res;
	}

    //TODO : How de we count the number of dice to roll and when to use the phantom dagger ?
    public void battle(Player player, Player victim, Tile[] loca){
		int player1AttackPower = rollDice(loca[0].getBuilding().getWarriors());
		int player2AttackPower = rollDice(loca[1].getBuilding().getWarriors());

    }

    
}
