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
 // Initialise a list of actions of current player
    
    
    
    
   

    }
        /* brouillon 2 

       
        public void playTurn() {
        Player currentPlayer = game.getCurrentPlayer();

        System.out.println("\n==== Player turn : " + currentPlayer.getName() + " ====\n");

        // getting available actions for the player 
        ArrayList<Action> availableActions = getAvailableActionsForPlayer(currentPlayer);

        // show menu
        for (int i = 0; i < availableActions.size(); i++) {
            System.out.println(i + " - " + availableActions.get(i).getClass().getSimpleName());
        }

        // user's choice
        int choice = ChoiceControl.inputControl(0, availableActions.size() - 1, "Choose your action : ");
        Action selectedAction = availableActions.get(choice);
        selectedAction.run();

        // checking the objective
        objectiveDone(game.getCurrentTurn());

        // next round
        nextTurn();
    }

    /**
     * return possible actions for the current player
     */ 
    
    /* private ArrayList<Action> getAvailableActionsForPlayer(Player player) {
        ArrayList<Action> actions = new ArrayList<>();

        actions.add(new BuyAction(player));
        // actions.add(new BuildArmyAction(player));
        // actions.add(new AttackAction(player));
        // actions.add(new ReplaceWithCampAction(player));
        // etc.

        return actions;
    }

    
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
