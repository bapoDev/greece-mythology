package extension.ares.objectives;

import core.Game;
import core.Player;

/**
 * TODO : for Livrable 4
 */
public class Invade implements Objective{

    private final Game game;

    public Invade(Game game) {
        this.game = game;
    }

    public boolean isDone(Player player) {
        return false;
    }
}
