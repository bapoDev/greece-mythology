package extension.ares;

import core.Game;
import extension.Extension;
import extension.ares.objectives.Objective;

// TODO : Remove comments after Action is merged
public class Ares extends Extension {

    Objective[] objList;
    // Action[] actionList;

    public Ares (Game game) {
        super(game);
        this.objList = new Objective[game.playerList.length];
    }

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

    /**
     * switches the turn, will get some more logic, for deliverable 4
     */
    private void nextTurn() {
        game.setCurrentTurn(game.getCurrentTurn()+1);
    }


}
