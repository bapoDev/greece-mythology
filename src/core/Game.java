package core;

import extension.Extension;
import region.Map;

public class Game {

    public final Extension ext;
    public final Map map;
    public final Player[] playerList;
    int currentTurn; // index of the playerList?
    boolean isPlaying = true;

    public Game(int mapSize, Extension ext, Player[] playerList) {
        this.map = new Map(mapSize);
        this.ext = ext;
        this.playerList = playerList;
        this.map.generate();
    }

    /**
     * plays the turn in its entirety
     * TODO : the whole turn logic with score management, resources etc...
     */
    void gameLoop() {
        this.ext.playTurn();
        this.map.printMap();
        if (this.currentTurn == this.playerList.length)
            this.currentTurn = 0;
        else
            this.currentTurn++;
    }

    /**
     * TODO : after merge, make this act function for the player to act ?? or put it in player and change this
     * @return the action to play
     */
//    Action playerAct() {
//        System.out.println("Which way, western gamer ?");
//        return (Action)"aaa";
//    }

    void endGame(Player winner) {
        System.out.println("HEIR OF FIRE DESTROYED");
        this.isPlaying = false;
    }

    public boolean getIsPlaying() {
        return this.isPlaying;
    }
}
