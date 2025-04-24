package core;

import extension.ares.Ares;
import extension.Demeter;

import java.util.Scanner;

/**
 * class for Launcher
 */
public class Launcher {

	// the game
	static Game game;
	// the replay boolean, true of you want to replay, false otherwise
	public static boolean replay = true;

	/**
	 * the entry-point
	 * @param args the cmdline arguments
	 * @throws Exception just in case...
	 */
	public static void main(String[] args) throws Exception {
		Scanner scanner = new Scanner(System.in);
		while (replay) {

			System.out.println("Welcome to the launcher !");
			System.out.println("Choose a game mode :");
			System.out.println("1 - Ares");
			System.out.println("2 - Demeter");

			int choice = 0;

			while (choice != 1 && choice != 2 && choice != 88224646) {
				System.out.print("Choose the game (1 ou 2) : ");
				if (scanner.hasNextInt()) {
					choice = scanner.nextInt();
				} else {
					scanner.next();
				}
				if (choice != 1 && choice != 2 && choice != 88224646){
					System.out.println("Invalid choice.");
				}
			}

			switch (choice) {
				case 1 :
					launchGame();
					game.setExt(new Ares(game, game.map));
					break;
				case 2 :
					launchGame();
					game.setExt(new Demeter(game, game.map));
					break;
				case 88224646 : // special code to open a test menu
					new DebugMenu();
					System.exit(0);
			}

			while (game.getIsPlaying()) {
				game.gameLoop();
			}
		}
		scanner.close();
	}

	/**
	 * launches the game and asks more info
	 */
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
