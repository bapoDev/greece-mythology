import core.Game;
import core.Player;
import extension.ares.Ares;
import extension.Demeter;

import java.util.Scanner;

public class Launcher {

    static Game game;


    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenue dans le Launcher !");
        System.out.println("Choisissez un mode de jeu :");
        System.out.println("1 - Ares");
        System.out.println("2 - Demeter");

        int choix = 0;

        while (choix != 1 && choix != 2 && choix != 88224646) {
            System.out.print("Entrez votre choix (1 ou 2) : ");
            if (scanner.hasNextInt()) {
                choix = scanner.nextInt();
            } else {
                scanner.next();
            }
            if (choix != 1 && choix != 2 && choix != 88224646){
                System.out.println("Choix invalide. Veuillez réessayer.");
            }
        }

        switch (choix) {
            case 1 :
                launchGame();
                game.setExt(new Ares(game, game.map));
                break;
            case 2 :
                launchGame();
                //game.setExt(new Demeter(game));
                break;
            case 88224646 : // special code to open a test menu
                new DebugMenu();
                System.exit(0);
        } 

        while (game.getIsPlaying()) {
            game.gameLoop();
        }
        scanner.close();
    }

    public static void launchGame() {
        Scanner input = new Scanner(System.in);

        System.out.println("What map size ? x/y");
        int mapLength = input.nextInt();
        int mapWidth = input.nextInt();
        input.nextLine();

        System.out.println("How many players ?");
        int numOfPlayers = input.nextInt();
        input.nextLine();

        Player[] playerList = new Player[numOfPlayers];

        for (int i = 0; i < numOfPlayers; i++) {
            System.out.println("Name of player " + i + " ?");
            String name = input.nextLine();
            playerList[i] = new Player(i, name);
        }
        game = new Game(mapLength, mapWidth, playerList);
    }
}
