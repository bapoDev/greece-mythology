package assets.action;

import core.Player;
/**
 * A abstract class that represent a action
 */
public abstract class Action {
    /**
    * The message that will be print if the action is successful
    */
    protected String message;
    /**
    * The player that perform the action
    */
    protected Player player;

    /**
     * the constructor of a action
     * @param pPlayer The player that perform the action
     */
    public Action(Player pPlayer){
        this.player = pPlayer;
    }

    /**
     * a method to execute the action
     */
    public void run(){
        //TODO
    }

}
