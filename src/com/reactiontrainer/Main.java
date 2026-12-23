package com.reactiontrainer;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		boolean running = true;
		
		ResultsManager resultsManager = new ResultsManager();
		
		while(running) {
			//Display the main menu
			displayMenu();
			System.out.print("Enter your choice: ");
			
			int choice = scan.nextInt();
			
			ReactionGame game = new ReactionGame();
			
			switch (choice) {
				case 1:
					game.startGame(scan);
					break;
				
				case 2:
					resultsManager.viewResults();
					break;
				
				case 3:
					System.out.println("Exiting Game...");
					running = false;
					break;
				
				default:
					System.out.println("Invalid choice.");
			}
			
		}
		scan.close();
		
	}
	
	public static void displayMenu() {
		System.out.println("================================");
		System.out.println(" REACTION TIME TRAINER");
		System.out.println("================================");
		System.out.println("1. Start Training");
		System.out.println("2. View Previous Results");
		System.out.println("3. Exit");
	}
}
