package utils;

import java.util.Scanner;

public class ChoiceControl {

    private static final Scanner scanner = new Scanner(System.in);

            
    /**
     * Control the user input to make sure it's a valid choice
     * @param min the lower value
     * @param max the max value
     * @param message the message to display
     * @return the choice of the user
     */
    public static int inputControl(int min,int max, String message){
        int choice =0;
        System.out.println(message);
        if(scanner.hasNextInt()){
            choice = scanner.nextInt();
        }else{
            scanner.next();
        }
        while(choice < min || choice > max ) {
            System.out.println("The chosen number is invalid.");
            System.out.println(message);
            if(scanner.hasNextInt()){
                choice = scanner.nextInt();
            }else{
                scanner.next();
            }
        }
        return choice;
    }
}
