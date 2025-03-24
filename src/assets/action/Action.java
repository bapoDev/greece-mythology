package assets.action;

import core.Player;

public abstract class Action {
    protected String message;
    protected Player player;

    public Action(Player pPlayer){
        this.player = pPlayer;
    }

    public void run(){
        //TODO
    }

}
