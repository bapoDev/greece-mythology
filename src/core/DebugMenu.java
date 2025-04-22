package core;

import java.util.Scanner;
import region.Map;
import assets.Resource;
import assets.action.*;

/** 
 * A menu to test certain features of the game
 * @param sc the scanner to get the user input
 */ 
public class DebugMenu{
    public Scanner sc = new Scanner(System.in);

    /**
     * Create a core.DebugMenu and launch the chooseOption function.
     */
    public DebugMenu(){
        System.out.println(" _____       _                   __  __                  ");
        System.out.println("|  __ \\     | |                 |  \\/  |                 ");
        System.out.println("| |  | | ___| |__  _   _  __ _  | \\  / | ___ _ __  _   _ ");
        System.out.println("| |  | |/ _ \\ '_ \\| | | |/ _` | | |\\/| |/ _ \\ '_ \\| | | |");
        System.out.println("| |__| |  __/ |_) | |_| | (_| | | |  | |  __/ | | | |_| |");
        System.out.println("|_____/ \\___|_.__/ \\__,_|\\__, | |_|  |_|\\___|_| |_|\\__,_|");
        System.out.println("                          __/ |                          ");
        System.out.println("                         |___/                          ");
        chooseOption();
    }

    /**
     * Get the wished option based on the user input
     */
    public void chooseOption(){
        int choice = inputControl(); 
        switch (choice) {
            case 1 :
            generateMap();
            break;
            case 2 :
            placeBuilding();
            break;
            case 3 :
            testActionList();
            break;
        }
    }

    /**
     * Control the user input to make sure it's a valid choice
     * @return the choice of the user
     */
    private int inputControl(){
        int choice =0;
        printMenu();
        if(sc.hasNextInt()){
            choice = sc.nextInt();
        }else{
            sc.next();
        }
        while(choice < 1 || choice > 3 ) {
            System.out.println("The chosen number is invalid.");
            printMenu();
            if(sc.hasNextInt()){
                choice = sc.nextInt();
            }else{
                sc.next();
            }
        }
        return choice;
    }

    /**
     * Display the menu that list all the options available
     */
    private void printMenu(){
        System.out.println("Choose a debug mode :");
        System.out.println("1 - Generate Map");
        System.out.println("2 - Place Building");
        System.out.println("3 - ActionList test");
    }

    /**
     * The generate map option...
     */
    public void generateMap(){
        Map map = new Map(10, 15);
        map.generate();
        map.printMap();
    }

    /**
     * The place building option...
     */
    public void placeBuilding(){
        System.out.println("Place Building");
        //TODO
    }

    public void testActionList(){
        System.out.println("action list");
        Game game = new Game(10,11,new Player[]{new Player(0, "william")});
        Map map = new Map(10, 15);
        map.generate();
        Player player1 = new Player(1, "william");
        player1.addAction(new BuildAction(player1,map, game));
        player1.addResources(Resource.ORES, 20);
        player1.addResources(Resource.SHEEP, 20);
        player1.addResources(Resource.WOOD, 20);
        player1.addResources(Resource.WHEAT, 20);
        Action choosenAction = player1.getAction(0);
        choosenAction.run();
        System.out.println(player1.getBuildingList().get(0).toString());
        System.out.println(player1.getBuildingList().get(0).getOwner());

    }
}
