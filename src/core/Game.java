package core;

import extension.Extension;
import region.Map;
import region.building.Building;

import static utils.ChoiceControl.inputControl;

public class Game {

	private Extension ext;
	public final Map map;
	public final Player[] playerList;
	int currentTurn = 0; // index of the playerList?
	int totalTurn = 0;
	private boolean isPlaying = true;

	/**
	 * constructor for Game
	 * @param mapLength the length of the map to generate
	 * @param mapWidth the width of the map to generate
	 * @param playerList the list of players (taken from core.Launcher)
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
		mapCheck();
		this.ext.playTurn();
		this.map.printMap();
		if (this.currentTurn+1 == this.playerList.length) {
			this.currentTurn = 0;
		}
		else {
			this.currentTurn++;
		}
		this.totalTurn++;
	}

	/**
	 * ends the game and announces the winner
	 * @param winner the winner of the game
	 */
	public void endGame(Player winner) {
		System.out.println(winner.getName() + " won the game !");
		int result = inputControl(0,1,"Do you want to replay ?");
		if (result == 0) {
			core.Launcher.replay = false;
		}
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
	 * returns the extension
	 * @return the extension
	 */
	public Extension getExt() {
		return this.ext;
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

	public int getTotalTurn() {
		return this.totalTurn;
	}

	public void mapCheck() {
		Player currentPlayer = playerList[currentTurn];
		for (int x = 0; x < map.length; x++) {
			for (int y = 0; y < map.width; y++) {
				Building currentBuilding = map.getTile(x,y).getBuilding();
				if (currentBuilding != null) {
					if (currentBuilding.getName() == "Port" && currentBuilding.getOwner() == currentPlayer) currentPlayer.setHasPort(true);
				}
			}
		}
	}
}