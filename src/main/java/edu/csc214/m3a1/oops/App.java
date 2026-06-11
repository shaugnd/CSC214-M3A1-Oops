package edu.csc214.m3a1.oops;

import java.util.OptionalInt;
import java.util.Scanner;

/**
 * Driver program for testing the {@link UserInput} class..
 */
public class App {
    /**
     * Runs the driver program.
     *
     * @param args command-line arguments passed to the program
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserInput userInput = new UserInput(scanner);

        System.out.println("Oops! Shall we try again?");
        System.out.println("This driver demonstrates the UserInput class.");
        System.out.println();

        // I'm going OptionalInt architecture here because my reading of current practice shows
        // that magic numbers are rightly frowned upon.  Also I have left over angst from debugging that
        // time of architecture, so why not try out some new toys, eh?
        OptionalInt menuChoice = userInput.getInteger(
                1,
                4,
                "Choose a menu option from 1 through 4: ",
                "Oops! That was not a valid menu choice. Shall we try again?",
                null
            );

        if (menuChoice.isPresent()) {
            System.out.println("You chose menu option " + menuChoice.getAsInt() + ".");
        } else {
            System.out.println("You exited the menu prompt.");
        }

        System.out.println();

        OptionalInt difficultyLevel = userInput.getInteger(
                1,
                10,
                "Choose a difficulty level from 1 through 10, or type default: ",
                "Oops! Difficulty must be a whole number from 1 through 10.",
                5
            );

        if (difficultyLevel.isPresent()) {
            System.out.println("Difficulty level set to " + difficultyLevel.getAsInt() + ".");
        } else {
            System.out.println("You exited the difficulty prompt.");
        }

        System.out.println();

        OptionalInt exitDemo = userInput.getInteger(
                100,
                200,
                "Enter a number from 100 through 200, or type exit: ",
                "Oops! That number must be from 100 through 200.",
                null
            );

        if (exitDemo.isPresent()) {
            System.out.println("You entered " + exitDemo.getAsInt() + ".");
        } else {
            System.out.println("Input cancelled by user.");
        }

        System.out.println();
        System.out.println("That's all folks!");

        scanner.close();
    }
}
