package extension;

import core.Game;

public abstract class Extension {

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