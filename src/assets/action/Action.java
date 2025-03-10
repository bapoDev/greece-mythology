package assets.action;

import assets.Player;

public abstract class Action {
    protected String message;
    protected Player player;

    public Action(Player pPlayer,String pMessage){
        this.player = pPlayer;
        this.message = pMessage;
    }

    public void run(){
        //TODO
    }

}
