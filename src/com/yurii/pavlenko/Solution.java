package com.yurii.pavlenko;

/**
 * Game score system demonstrating manual exception throwing and validation.
 */
public class Solution {

    /**
     * Displays a positive score or throws an exception for non-positive values.
     * @param currentScore the score to display
     */
    public static void displayPositiveScore(int currentScore) {
        if (currentScore <= 0) {
            throw new IllegalArgumentException("Cannot display negative score! The number is negative.");
        }
        System.out.println("Current score: " + currentScore);
    }

    public static void main(String[] args) {
        displayPositiveScore(50);

        try {
            displayPositiveScore(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}