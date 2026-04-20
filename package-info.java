package com.srm.java;
import java.util.Scanner;5
public class tictactoe {
	    // Method to get user input
	    public static int getUserSlot() {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter a slot number (1-9): ");
	        int slot = scanner.nextInt();

	        return slot; // Return the entered value to game logic
	    }

	    public static void main(String[] args) {
	        int chosenSlot = getUserSlot();

	        System.out.println("You selected slot: " + chosenSlot);
	    }


}
