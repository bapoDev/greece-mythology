package extension.ares.objectives;

import core.Player;

/**
 * TODO : for Livrable 4
 */
public interface Objective {

    /**
     * checks if the objective is done
     * @return true if the obj is done, false otherwise
     */
	boolean isDone(Player player);
}
