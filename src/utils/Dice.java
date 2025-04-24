package utils;

import java.util.Random;

/**
 * class for Dice
 */
public class Dice {

    // the random object
    public static Random rand = new Random();

    /**
     * rolls the dice
     * @param max the maximum value of the dice
     * @return the result
     */
    public static int rollDice(int max){
        return rand.nextInt(max) +1;
    }
}
