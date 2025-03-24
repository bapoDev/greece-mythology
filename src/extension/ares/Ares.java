package extension.ares;

import core.Game;
import assets.action.Action;
import extension.Extension;
import extension.ares.objectives.Objective;

/**
 * class for the Ares Extension
 */
public class Ares extends Extension {

    Objective[] objList;

    // TODO : Changer le type pour être accordé avec les classes Action
    Action[] actionList;

    /**
     * Initializes Ares
     * @param game the game to attach the extension to
     */
    public Ares (Game game) {
        super(game);
        this.objList = new Objective[game.playerList.length];
    }

    /**
     * @see Extension#playTurn()
     */
    @Override
    public void playTurn() {
        System.out.println("Choose an action:");

        /*
        for (Action a : actionList) {
            System.out.println(a.toString());
        }

        action = actionList[inputControl(0, actionList.length, "")];

        if (action.isPossible()) {
            a.run();
        }
         */
    }

    /**
     * Unique to Ares
     * checks if the given player has completed their objective
     * @param playerId the player id (the index in the playerList)
     */
    private void objectiveDone(int playerId) {
        if (objList[playerId].isDone()) {
            game.endGame(game.playerList[playerId]);
        }
    }
}


