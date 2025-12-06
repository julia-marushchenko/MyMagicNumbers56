/**
 *  Java program to find numbers from ArrayList dividable by 3.
 */
package com.numbers;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {


        // Creating a list with random integer numbers.
        List<Integer> list = new ArrayList<>();

        // Adding 56 random numbers
        for (int index = 0; index < 56; index++) {

            list.add(new Random().nextInt());

        }

        // Checking that numbers are dividable by 3 and printing result to console.
        for (int index = 0; index < 56; index++) {

            // Creating temporal variable to store number.
            int number = list.get(index);

            // Condition.
            if (number % 3 == 0) {

                System.out.println(number + " is dividable by 3.");
                
            }

        }
    }
}