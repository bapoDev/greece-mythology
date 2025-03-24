package extension;

import core.Game;
import assets.action.Action;

/**
 * class for the Demeter Extension
 */
public class Demeter extends Extension {

    // TODO : Changer le type pour être accordé avec les classes Action
    Action[] actionList;

    /**
     * Initializes Demeter
     *
     * @param game the game to attach the extension to
     */
    public Demeter(Game game) {
        super(game);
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
     * Unique to Demeter
     * checks if the score of the current player is 12 or more
     * @param playerId the player id (the index of the playerList)
     */
    private void checkScore(int playerId) {
        if (game.playerList[playerId].getScore() >= 12) {
            game.endGame(game.playerList[playerId]);
        }
    }

}

