package extension.ares.objectives;

import core.Game;
import core.Player;

/**
 * class for ArmyObj
 */
public class ArmyObj implements Objective{

    // the game
    Game game;

    /**
     * constructor for ArmyObj
     * @param game the game
     */
    public ArmyObj(Game game) {
        this.game = game;
    }

    /**
     * checks if the objective is done
     * @param player the player to check
     * @return true if the objective is done, false otherwise
     */
    public boolean isDone(Player player) {
        return player.getWarriors() >= 50;
    }

    /**
     * displays the objective during the game
     * @return the objective during the game
     */
    @Override
    public String toText() {
        return "You need to get 50 warriors in your inventory to win !";
    }
}
