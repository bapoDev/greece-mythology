package core;

import assets.Player;
import extension.Extension;
import region.Map;

public class Game {

    private Extension ext;
    public final Map map;
    public final Player[] playerList;
    int currentTurn; // index of the playerList?
    private boolean isPlaying = true;

    public Game(int mapSize, Player[] playerList) {
        this.map = new Map(mapSize);
        this.playerList = playerList;
        this.map.generate();
    }

    /**
     * plays the turn in its entirety
     * TODO : the whole turn logic with score management, resources etc...
     */
    private void gameLoop() {
        this.ext.playTurn();
        this.map.printMap();
        if (this.currentTurn == this.playerList.length)
            this.currentTurn = 0;
        else
            this.currentTurn++;
    }

    public void endGame(Player winner) {
        System.out.println("HEIR OF FIRE DESTROYED");
        this.isPlaying = false;
    }

    public boolean getIsPlaying() {
        return this.isPlaying;
    }

    public void setCurrentTurn(int newValue) {
        this.currentTurn = newValue;
    }

    public int getCurrentTurn() {
        return this.currentTurn;
    }

    public void setExt(Extension ext) {
        if (this.ext == null) {
            this.ext = ext;
        } else {
            throw new IllegalStateException("The game has been changed after initialization, this is either really bad luck or you tried to break the game, either way, restart.");
        }
    }

    /**
     * switches the turn, will get some more logic, for deliverable 4
     */
    private void nextTurn() {
        this.setCurrentTurn(this.getCurrentTurn() + 1);
    }
}