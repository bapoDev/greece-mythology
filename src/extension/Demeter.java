package extension;

import core.Game;
import core.Player;
import utils.ChoiceControl;
import assets.action.*;
import assets.action.demeter.*;

/**

 */
public class Demeter extends Extension {

    public Demeter(Game game) {
        super(game);
        
        // adding specific Demeter's actions for each player 

        for (Player player : game.playerList) {
            player.addAction(new BuildFarmAction(player, game.map));    
            player.addAction(new BuildPortAction(player, game.map));        
            player.addAction(new UpgradeFarmAction(player, game.map));      
            player.addAction(new TradeWithPort(player));                   
            player.addAction(new TradeAction(player));                     
            player.addAction(new BuyThiefAction(player));                    
            player.addAction(new UseThiefAction(player, game));               
        }
    }

    @Override
    public void playTurn() {
        Player currentPlayer = game.playerList[game.currentPlayerId];

        System.out.println("\n--- Tour de " + currentPlayer.getName() + " ---");
        currentPlayer.printRes();

        System.out.println("Actions disponibles :");
        for (int i = 0; i < currentPlayer.getActions().size(); i++) {
            System.out.println(i + " - " + currentPlayer.getAction(i));
        }

        int choix = ChoiceControl.askChoice(0, currentPlayer.getActions().size() - 1, "Choisissez une action :");
        Action action = currentPlayer.getAction(choix);

        if (action.isPossible()) {
            action.run();
        } else {
            System.out.println("Action impossible.");
        }

        // win check
        if (checkVictory(currentPlayer)) {
            System.out.println("🎉 " + currentPlayer.getName() + " a gagné avec " + currentPlayer.getScore() + " points ! 🎉");
            game.setIsPlaying(false);
        }

        game.nextPlayer();
    }

    /**
     * Win condition : 12 points or more
     */
    public boolean checkVictory(Player player) {
        return player.getScore() >= 12;
    }
}
