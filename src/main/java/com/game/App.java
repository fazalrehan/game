package com.game;

import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int number = rand.nextInt(100) + 1;
        int guess = 0;

        System.out.println("Guess a number between 1 and 100!");

        while (guess != number) {
            System.out.print("Enter guess: ");
            guess = sc.nextInt();

            if (guess < number) {
                System.out.println("Too low!");
            } else if (guess > number) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct! You win 🎉");
            }
        }

        sc.close();
    }
}
