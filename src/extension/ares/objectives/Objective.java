package extension.ares.objectives;

import core.Player;

/**
 * interface for the Objectives in Ares
 */
public interface Objective {

    /**
     * checks if the objective is done
     * @return true if the obj is done, false otherwise
     */
	boolean isDone(Player player);

	/**
	 * returns the description
	 * @return the description
	 */
	String toText();
}
