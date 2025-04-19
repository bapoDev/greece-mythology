package core;

import extension.Extension;
import region.Map;

public class Game {

    private Extension ext;
    public final Map map;
    public final Player[] playerList;
    int currentTurn = 0; // index of the playerList?
    private boolean isPlaying = true;

    /**
     * constructor for Game
     * @param mapLength the length of the map to generate
     * @param mapWidth the width of the map to generate
     * @param playerList the list of players (taken from Launcher)
     */
    public Game(int mapLength, int mapWidth,Player[] playerList) {
        this.map = new Map(mapLength, mapWidth);
        this.playerList = playerList;
        this.map.generate();
        this.map.printMap();
    }

    /**
     * plays the turn in its entirety
     * TODO : the whole turn logic with score management, resources etc...
     */
    public void gameLoop() {
        this.ext.playTurn();
        this.map.printMap();
        if (this.currentTurn+1 == this.playerList.length)
            this.currentTurn = 0;
        else
            this.currentTurn++;
    }

    /**
     * ends the game and announces the winner
     * @param winner the winner of the game
     */
    public void endGame(Player winner) {
        System.out.println("HEIR OF FIRE DESTROYED");
        this.isPlaying = false;
    }

    /**
     * returns true if the game is ongoing
     * @return true if the game is ongoing
     */
    public boolean getIsPlaying() {
        return this.isPlaying;
    }

    /**
     * sets the playing state of the game
     */
    public void setIsPlaying(boolean isPLaying) {
        this.isPlaying = isPLaying;
    }

    /**
     * sets the turn to a playerId
     * @param newValue the playerId
     */
    public void setCurrentTurn(int newValue) {
        this.currentTurn = newValue;
    }

    /**
     * returns the playerId who's playing currently
     * @return the playerId who's playing currently
     */
    public int getCurrentTurn() {
        return this.currentTurn;
    }

    /**
     * set the extension to play
     * @param ext the extension (Ares or Demeter for now)
     */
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