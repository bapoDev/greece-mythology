package extension.ares.objectives;

import core.Game;
import core.Player;

/**
 * TODO : for Livrable 4
 */
public class ArmyObj implements Objective{

    Game game;

    public ArmyObj(Game game) {
        this.game = game;
    }

    public boolean isDone(Player player) {
        return player.getWarriors() > 50;
    }
}
