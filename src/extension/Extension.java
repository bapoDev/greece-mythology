package extension;

import core.Game;

public abstract class Extension {

    protected Game game;

    // TODO : Ares, Demeter + this class
    public Extension(Game game) {
        this.game = game;
    }

    public abstract void playTurn();
}