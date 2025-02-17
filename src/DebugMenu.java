import java.util.Scanner;
import region.Map;

public class DebugMenu{
    public Scanner sc = new Scanner(System.in);
    public DebugMenu(){
        chooseOption();
    }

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

    private int inputControl(){
        int choice =0;
        printMenu();
        if(sc.hasNextInt()){
            choice = sc.nextInt();
        }else{
            sc.next();
        }
        while(choice < 1 || choice > 2 ) {
            System.out.println("The choosen number is invalid.");
            printMenu();
            if(sc.hasNextInt()){
                choice = sc.nextInt();
            }else{
                sc.next();
            }
        }
        return choice;
    }

    private void printMenu(){
        System.out.println("Choose a debug mode :");
        System.out.println("1 - Generate Map");
        System.out.println("2 - Place Building");
    }

    public void generateMap(){
        Map map = new Map(10);
        try{
            map.generate();
        }catch(Exception e){
            System.out.println("Somting went wrong!");
            e.printStackTrace();
        }
        map.printMap();
    }

    public void placeBuilding(){
        System.out.println("Place Building");
        //TODO
    }
}
