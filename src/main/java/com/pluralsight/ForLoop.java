package com.pluralsight;
import java.lang.Thread;

public class ForLoop {
    public static void main(String[] args) throws InterruptedException {


        // for loop use's i-- to count down from 10 to launch mimicking a missile takeoff sequence.


        for (int i = 11; i > 1; i--){

            // thread.sleep methods delays the console step output by 1000 milliseconds , the result is a cool countdown effect.

            Thread.sleep(1000);

            System.out.println( i - 1);

        }
        System.out.println("Launch!");


    }
}