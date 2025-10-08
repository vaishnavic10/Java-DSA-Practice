package com.basics;
import java.util.Random;
import java.util.Scanner;

public class Project1 {
 //Number game
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        Random random = new Random();
	        int randomNumber;
	        int maxAttempts = 10; // Maximum allowed attempts
	        boolean playAgain = true;
	        int score = 0;

	        while (playAgain) {
	            randomNumber = random.nextInt(100) + 1; // Generate a random number between 1 and 100
	            int attempts = 0;
	            System.out.println("Guess the number between 1 and 100.");
	            while (attempts < maxAttempts) {
	                System.out.print("Enter your guess: ");
	                int userGuess = scanner.nextInt();
	                attempts++;

	                if (userGuess == randomNumber) {
	                    System.out.println("Congratulations You guessed correctly.");
	                    score++;
	                    break;
	                } else if (userGuess > randomNumber) {
	                    System.out.println("Too high!");
	                } else {
	                    System.out.println("Too low!");
	                }
	            }

	            if (attempts >= maxAttempts) {
	                System.out.println("Sorry, you didn't guess the number. The correct number was " + randomNumber + ".");
	            }

	            System.out.println("Your score: " + score);
	            System.out.print("Play again? (y/n): ");
	            String replay = scanner.next();
	            playAgain = replay.equalsIgnoreCase("y");//equalsIgnoreCase-this method is used to determine weather the user wants to play the game again
	        }

	        scanner.close();
	    }
	}
	