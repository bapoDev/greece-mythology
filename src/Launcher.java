import java.util.Scanner;
import region.Map;

public class Launcher {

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
            if (choix != 1 && choix != 2){
                System.out.println("Choix invalide. Veuillez réessayer.");
            }
        }
        
        switch (choix) {
            case 1 :
                lancerAres();
                break;
            case 2 :
                lancerDemeter();
                break;
            case 88224646 : // special code to open a test menu
                debugMenu();
                break;
        } 

        scanner.close();
    }
    public static void lancerAres() {
        System.out.println("Mode Ares lancé !");
    }

    public static void lancerDemeter() {
        System.out.println("Mode Demeter lancé !");
    }

    public static void debugMenu() throws Exception
    {
        System.out.println("Choose a debug mode :");
        Map map = new Map(10);
        map.generate();
        map.printMap();
    }

}
