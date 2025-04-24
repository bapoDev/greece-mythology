import core.Player;
import region.Map;
import region.building.*;

import java.util.Scanner;

/**
 * class for Livrable 2
 */
public class Livrable2 {
    /**
     * entry-point for Livrable 2
     * @param args the cmdline args
     */
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        if (args.length != 2) {
            throw new IllegalArgumentException("Wrong number of arguments, expected 1. Usage : \n java -jar Livrable2.jar <size_of_map>");
        } else if (Integer.parseInt(args[0]) < 10) {
            throw new IllegalArgumentException("The map should be equal or bigger than 10.");
        }
        Player p1 = new Player(0, "Flying Whale");
        Map map = new Map(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        map.generate();
        map.printMap();

        int posX;
        int posY;

        System.out.println("Where do you want to place the Army ?");
        posX = input.nextInt();
        posY = input.nextInt();
        System.out.printf("Placed building at %s, %s%n", posX, posY);
        Army b1 = new Army(p1);
        map.placeBuilding(b1, posX, posY);

        System.out.println("Where do you want to place the Camp ?");
        posX = input.nextInt();
        posY = input.nextInt();
        System.out.printf("Placed building at %s, %s%n", posX, posY);
        Camp b2 = new Camp(p1);
        map.placeBuilding(b2, posX, posY);

        System.out.println("Where do you want to place the Farm ?");
        posX = input.nextInt();
        posY = input.nextInt();
        System.out.printf("Placed building at %s, %s%n", posX, posY);
        Farm b3 = new Farm(p1);
        map.placeBuilding(b3, posX, posY);

        System.out.println("Where do you want to place the Exploitation ?");
        posX = input.nextInt();
        posY = input.nextInt();
        System.out.printf("Placed building at %s, %s%n", posX, posY);
        Exploitation b4 = new Exploitation(p1);
        map.placeBuilding(b4, posX, posY);

        System.out.println("Where do you want to place the Port ?");
        posX = input.nextInt();
        posY = input.nextInt();
        System.out.printf("Placed building at %s, %s%n", posX, posY);
        Port b5 = new Port(p1);
        map.placeBuilding(b5, posX, posY);

        map.printMap();
    }
}
