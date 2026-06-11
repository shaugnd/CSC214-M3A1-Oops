package edu.csc214.m3a1.oops;

import java.util.OptionalInt;

import java.util.Scanner;

/**
 * Provides reusable methods for getting validated input from a user.
 *
 * <p>This class is designed to keep input validation logic out of the main
 * application. It can be reused anywhere a program needs to ask the user for
 * an integer within a specific range.  Other data types to be added later, maybe.</p>
 */


public class UserInput {
    private static final String EXIT_COMMAND = "exit";
    private static final String DEFAULT_COMMAND = "default";

    private final Scanner scanner;

    /**
     * Creates a user input helper.
     *
     * @param scanner the Scanner used to read user input
     */
    public UserInput(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Gets an integer from the user within a specified range.
     *
     * <p>The user may enter "exit" to abort the input process. If a default
     * value is provided, the user may enter "default" to use that value.</p>
     *
     * @param lowerBound the smallest valid integer
     * @param upperBound the largest valid integer
     * @param prompt the message shown to the user
     * @param errorMessage the message shown after invalid input
     * @param defaultValue the default value to use, or null if there is no default
     * @return an OptionalInt containing the valid input, or OptionalInt.empty() if the user exits
     */
    public OptionalInt getInteger(int lowerBound,
                                  int upperBound,
                                  String prompt,
                                  String errorMessage,
                                  Integer defaultValue) {


        validateBounds(lowerBound, upperBound);
        validateDefaultValue(lowerBound, upperBound, defaultValue);

        while (true) {
            System.out.print(prompt);
            String rawInput = scanner.nextLine().trim();

            if (rawInput.equalsIgnoreCase(EXIT_COMMAND)) {
                return OptionalInt.empty();
            }

            if (rawInput.equalsIgnoreCase(DEFAULT_COMMAND) && defaultValue != null) {
                return OptionalInt.of(defaultValue);
            }

            try {
                int value = Integer.parseInt(rawInput);

                if (value >= lowerBound && value <= upperBound) {
                    return OptionalInt.of(value);
                }

                System.out.println(errorMessage);
            } catch (NumberFormatException exception) {
                System.out.println(errorMessage);
            }
         }
    }


    // Okay, so I'm probably overdoing it with the private validation methods, but this is how I would do
    // it in my own program, so it makes sense to do it here.
    // Also, new toys rule.
    
    /**
     * Validates that the lower bound is not greater than the upper bound.
     *
     * @param lowerBound the smallest valid integer
     * @param upperBound the largest valid integer
     */
    private void validateBounds(int lowerBound, int upperBound) {
        if (lowerBound > upperBound) {
            throw new IllegalArgumentException("Lower bound cannot be greater than upper bound.");
        }
    }

    /**
     * Validates that the default value is inside the allowed range.
     *
     * @param lowerBound the smallest valid integer
     * @param upperBound the largest valid integer
     * @param defaultValue the default value to check
     */
    private void validateDefaultValue(int lowerBound, int upperBound, Integer defaultValue) {
        if (defaultValue == null) {
            return;
        }

        if (defaultValue < lowerBound || defaultValue > upperBound) {
            throw new IllegalArgumentException("Default value must be within the allowed range.");
        }
    }
}
