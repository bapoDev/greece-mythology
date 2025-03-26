package utils;

import java.util.PriorityQueue;
import java.util.Random;

public class Dice {

    public static Random rand = new Random();

    public static int rollDice(int max){
        return rand.nextInt(max) +1;
    }

    public static PriorityQueue<Integer> rollDice(int nb,int max){
        PriorityQueue<Integer> result = new PriorityQueue<Integer>();
        for(int i = 0; i<nb;i++){
            result.add(max);
        }
        return result;
    }



}
