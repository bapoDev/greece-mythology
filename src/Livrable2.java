import region.Map;
import region.building.*;


public class Livrable2 {
    public static void main(String[] args) {
        if (args.length != 1) {
            throw new IllegalArgumentException("Wrong number of arguments, expected 1. Usage : \n java -jar Livrable2.jar <size_of_map>");
        } else if (Integer.parseInt(args[0]) < 10) {
            throw new IllegalArgumentException("The map should be equal or bigger than 10.");
        }

        Map map = new Map(Integer.parseInt(args[0]));
        map.generate();
        map.printMap();

        Army b1 = new Army();
        Camp b2 = new Camp();
        Exploitation b3 = new Exploitation();
        Farm b4 = new Farm();
        Port b5 = new Port();


        map.placeBuilding(b1, 0, 0);
        System.out.println("Placed building at 0, 0");
        System.out.println(b1);
        map.placeBuilding(b2, 5, 3);
        System.out.println("Placed building at 5, 3");
        System.out.println(b2);
        map.placeBuilding(b3, 2, 1);
        System.out.println("Placed building at 2, 1");
        System.out.println(b3);
        map.placeBuilding(b4, 8, 5);
        System.out.println("Placed building at 8, 5");
        System.out.println(b4);
        map.placeBuilding(b5, 1, 1);
        System.out.println("Placed building at 1, 1");
        System.out.println(b5);

        map.printMap();
    }
}
