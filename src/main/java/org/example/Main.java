package org.example;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean continueGame = true;

        while(continueGame) {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();
            int hiddenNumber = random.nextInt(1, 100);
            int attempts = 0;
            int dificulty;
            int trys;

            System.out.println("Please select the difficulty level: ");
            System.out.println("1. Easy (10 chances)");
            System.out.println("2. Medium (5 chances)");
            System.out.println("3. Hard (3 chances)");
            System.out.println("\nEnter your choice: ");

            dificulty = scanner.nextInt();

            System.out.println("Great! You have selected the Medium difficulty level.");
            System.out.println("Let's start the game!");

            switch (dificulty) {
                case 1:
                    trys = 10;
                    break;
                case 2:
                    trys = 5;
                    break;
                case 3:
                    trys = 3;
                    break;
                default:
                    trys = 10;
                    break;
            }

            while (trys > 0) {
                System.out.print("Enter your guess: ");
                 int guess = scanner.nextInt();
                 trys--;
                 attempts++;
                 if (guess == hiddenNumber) {
                     System.out.println("Congratulations! You guessed the correct number in " + attempts + " attempts.");
                     break;
                 } else if (guess > hiddenNumber) {
                     System.out.println("Incorrect! The number is less than " + guess);
                 } else if (guess < hiddenNumber) {
                     System.out.println("Incorrect! The number is greater than " + guess);
                 }
            }
        }
    }
}