package assets.action;

import core.Player;

public class AttackAction extends Action{

    private Player player2;
    
    public AttackAction(Player player, Player player2){
        super(player);
        this.player2 = player2;
    }
}
