package extension;

import core.Game;

/**
 * class for Extension
 */
public abstract class Extension {

    // the game
    protected Game game;

    /**
     * constructor for Extension
     * @param game the game to attach the extension to
     */
    public Extension(Game game) {
        this.game = game;
    }

    /**
     * plays the turn and applies all the game logic
     */
    public abstract void playTurn();
}