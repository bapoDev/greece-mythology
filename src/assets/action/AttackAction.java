package assets.action;

import core.Player;

public class AttackAction extends Action{

    /**The player to attack */
    private Player player2;
    
    /**
	 * Build a object "AttackAction"
	 * @param player The player that perform the action
     * @param player2 The player to attack
	 */
    public AttackAction(Player player, Player player2){
        super(player);
        this.player2 = player2;
    }

    public void run(){

    }

    //TODO : How de we count the number of dice to roll and when to use the phantom dagger ?
    public void battle(){

    }

    
}
