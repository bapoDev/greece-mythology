import java.util.Scanner;

public class GameLauncher {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenue dans le Game Launcher !");
        System.out.println("Choisissez un mode de jeu :");
        System.out.println("1 - Ares");
        System.out.println("2 - Demeter");

        int choix = 0;

        while (choix != 1 && choix != 2) {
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
        } 

        scanner.close();
    }
    public static void lancerAres() {
        System.out.println("Mode Ares lancé !");
    }

    public static void lancerDemeter() {
        System.out.println("Mode Demeter lancé !");
    }

}