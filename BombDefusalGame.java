package com.BomTimer;

import java.util.*;

public class BombDefusalGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] wires = {"Red", "Blue", "Green", "Yellow", "Black"};

        int correctWireIndex = random.nextInt(wires.length);
        int attempts = 3; // timer feel

        System.out.println("💣 Bomb Defusal Game");
        System.out.println("Cut the correct wire to defuse the bomb!");
        System.out.println("You have only 3 attempts!");

        while (attempts > 0) {

            System.out.println("\nAvailable wires:");
            for (int i = 0; i < wires.length; i++) {
                System.out.println((i + 1) + ". " + wires[i]);
            }

            System.out.print("Choose wire number to cut: ");
            int choice = sc.nextInt() - 1;

            if (choice < 0 || choice >= wires.length) {
                System.out.println("Invalid choice!");
                continue;
            }

            if (choice == correctWireIndex) {
                System.out.println("🎉 Bomb Defused Successfully!");
                return;
            } else {
                attempts--;
                System.out.println("❌ Wrong wire!");

                if (attempts > 0) {
                    System.out.println("Attempts left: " + attempts);
                }
            }
        }

        System.out.println("💥 BOOM! Bomb exploded!");
        sc.close();
    }
}