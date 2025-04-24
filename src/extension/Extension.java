package extension;

import core.Game;
import region.Map;

/**
 * class for Extension
 */
public abstract class Extension {

    // the game
    protected Game game;
    protected Map map;

    /**
     * constructor for Extension
     * @param game the game to attach the extension to
     * @param map the map
     */
    public Extension(Game game, Map map) {
        this.game = game;
        this.map = map;
    }

    /**
     * plays the turn and applies all the game logic
     */
    public abstract void playTurn();
}