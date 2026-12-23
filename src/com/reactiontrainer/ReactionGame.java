package com.reactiontrainer;
import java.util.Random;
import java.util.Scanner;
public class ReactionGame {
	
	private int totalRounds;
	private Random random = new Random();
	private ResultsManager resultsManager = new ResultsManager();
	
	//Create the total rounds and gets it
	public ReactionGame() {
		this.totalRounds = 5;
	}
	
	public int getTotalRounds() {
		return totalRounds;
	}
	
	public void startGame(Scanner scanner) {
		int roundnum = 1;
		GameStats stats = new GameStats();
		System.out.println("Training is now in session!");
		System.out.println("Total Rounds: " + getTotalRounds());
		/*
		 * Causes a delay when starting the game to create a representation
		 * of accuracy simulation
		 */
		while(roundnum <= totalRounds) {
			System.out.println("Round " + roundnum + " of " + totalRounds);
			System.out.println("Get ready...");
			int delay = random.nextInt(3001) + 2000;
			
			try {
				Thread.sleep(delay);
			} catch(InterruptedException e) {
				System.out.println("Training interrupted.");
				Thread.currentThread().interrupt();
				return;
			}
			
			char targetLetter = generateLetter();
			
			System.out.println("Type the letter: " + targetLetter);
			
			//Create the reaction time in ms
			long startTime = System.nanoTime();
			
			String userInput = scanner.next();
			
			long endTime = System.nanoTime();
			
			long responseTime = (endTime - startTime) / 1000000;
			
			stats.recordResponseTime(responseTime);
			
			//Compare the letters and execute the following statements
			if(userInput.equalsIgnoreCase(String.valueOf(targetLetter))) {
				System.out.println("Correct!");
				stats.recordCorrect();
			}
			else {
				System.out.println("Incorrect!");
				System.out.println("The correct letter was " + targetLetter);
				stats.recordIncorrect();
			}
			//Display the response time
			System.out.println("Response time: " + responseTime + " ms");
			roundnum++;
		}
		
		//End results
		System.out.println("\n");
		System.out.println("========== SESSION RESULTS ==========");
		System.out.println("Total Rounds: " + stats.getTotalResponses());
		System.out.println("Correct Responses: " + stats.getCorrectResp());
		System.out.println("Incorrect Responses: " + stats.getIncorrectResp());
		System.out.printf("Accuracy: %.2f%%%n", stats.calculateAccuracy());
		System.out.println("======================================");
		System.out.println("\n");
		System.out.println("======== RESPONSE TIMES ==========");
		stats.displayResponseTimes();
		System.out.printf("Average response time: %.2f ms%n", stats.calculateAverageResponseTime());
		System.out.println("Fastest response time: " + stats.getFastestTesponseTime() + " ms");
		System.out.println("Slowest response time: " + stats.getSlowestResponseTime() + " ms");
		System.out.println("==================================");
		System.out.println("\n");
		//Save the results
		resultsManager.saveResults(stats);
	}
	
	public char generateLetter() {
		
		char[] letters = {'A', 'B', 'C', 'D', 'E'};
		
		int indx = random.nextInt(letters.length);
		
		return letters[indx];
	}
	
}
