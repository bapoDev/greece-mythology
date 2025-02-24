import region.Map;

public class Livrable2 {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Wrong number of arguments, expected 1. Usage : \n java -jar Livrable2.jar <size_of_map>");
        } else if (Integer.parseInt(args[0]) < 10) {
            System.err.println("The map should be equal or bigger than 10");

        }

        Map map = new Map(Integer.parseInt(args[0]));
        map.generate();
        map.printMap();
    }
}
