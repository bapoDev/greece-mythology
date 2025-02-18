import java.util.Scanner;
import region.Map;


/** 
 * A menu to test certain features of the game
 * @param sc the scanner to get the user input
 */ 
public class DebugMenu{
    public Scanner sc = new Scanner(System.in);

    /**
     * Create a DebugMenu and launch the chooseOption function.
     */
    public DebugMenu(){
        System.out.println("""
░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
░      ░░░░░░░░░░░░░░░░   ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░   ░░░░░░░   ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
▒   ▒▒▒   ▒▒▒▒▒▒▒▒▒▒▒▒▒   ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒  ▒   ▒▒▒    ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒
▒   ▒▒▒▒   ▒▒▒▒   ▒▒▒▒▒   ▒▒▒▒▒▒▒   ▒▒   ▒▒     ▒▒▒▒▒▒▒▒▒   ▒   ▒ ▒   ▒▒▒▒   ▒▒▒▒▒   ▒   ▒▒▒   ▒▒   
▓   ▓▓▓▓   ▓▓  ▓▓▓   ▓▓   ▓   ▓▓▓   ▓▓   ▓   ▓▓   ▓▓▓▓▓▓▓   ▓▓   ▓▓   ▓▓  ▓▓▓   ▓▓▓   ▓▓   ▓   ▓▓   
▓   ▓▓▓▓   ▓         ▓▓   ▓▓▓   ▓   ▓▓   ▓  ▓▓▓   ▓▓▓▓▓▓▓   ▓▓▓  ▓▓   ▓         ▓▓▓   ▓▓   ▓   ▓▓   
▓   ▓▓▓   ▓▓  ▓▓▓▓▓▓▓▓▓   ▓▓▓   ▓   ▓▓   ▓    ▓   ▓▓▓▓▓▓▓   ▓▓▓▓▓▓▓   ▓  ▓▓▓▓▓▓▓▓▓▓   ▓▓   ▓   ▓▓   
█      ███████     ████   █   █████      █████   ████████   ███████   ███     ████    ██   ███      
████████████████████████████████████████████    ████████████████████████████████████████████████████

        """);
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
        while(choice < 1 || choice > 2 ) {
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
    }

    /**
     * The generate map option...
     */
    public void generateMap(){
        Map map = new Map(10);
        try{
            map.generate();
        }catch(Exception e){
            System.out.println("Someting went wrong!");
            e.printStackTrace();
        }
        map.printMap();
    }

    /**
     * The place building option...
     */
    public void placeBuilding(){
        System.out.println("Place Building");
        //TODO
    }
}
