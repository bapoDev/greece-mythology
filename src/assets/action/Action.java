package assets.action;

import core.Player;
/**
 * An abstract class that represent an action
 */
public abstract class Action {
    /**
    * The message that will be print if the action is successful
    */
    protected String message;
    /**
    * The player that performs the action
    */
    protected Player player;

    /**
     * the constructor of an action
     * @param pPlayer The player that performs the action
     */
    public Action(Player pPlayer){
        this.player = pPlayer;
    }

    /**
     * a method to execute the action
     */
    public abstract void run();


}
