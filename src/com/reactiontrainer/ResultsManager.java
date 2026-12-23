package com.reactiontrainer;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.FileNotFoundException;

public class ResultsManager {
	private static final String FILENAME = "training_results.txt";
	
	public void saveResults(GameStats stats) {
		
		//Create the local time and date
		LocalDateTime now = LocalDateTime.now();
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		
		String timestamp = now.format(formatter);
		
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILENAME, true))){
			
			bw.write("========== TRAINING SESSION =========");
			
			bw.newLine();
			
			bw.write("Date: " + timestamp);
			bw.newLine();
			
			bw.write("Total rounds: " + stats.getTotalResponses());
			bw.newLine();
			
			bw.write("Correct responses: " + stats.getCorrectResp());
			bw.newLine();
			
			bw.write("Incorrect responses: " + stats.getIncorrectResp());
			bw.newLine();
			
			bw.write(String.format("Accuracy: %.2f%%", stats.calculateAccuracy()));
			bw.newLine();

			bw.write(String.format("Average response time: %.2f ms", stats.calculateAverageResponseTime()));
			bw.newLine();
			
			bw.write("Fastest response time: " + stats.getFastestTesponseTime() + " ms");
			bw.newLine();
			
			bw.write("Slowest response time: " + stats.getSlowestResponseTime() + " ms");
			bw.newLine();
			
			bw.write("=====================================");
			bw.newLine();
			bw.newLine();
			
			} catch (IOException e) {
			System.out.println("Cannot save results.");
			System.out.println(e.getMessage());
			
			return;
		}
		System.out.println("Training results successfully saved!");
	}
	
	public void viewResults() {
		
		try(BufferedReader br = new BufferedReader(new FileReader(FILENAME))){
			
			String line;
			
			System.out.println("\n========== TRAINING HISTORY ==========");
			
			while((line = br.readLine()) != null) {
				System.out.println(line);
			}
		} catch (FileNotFoundException e) {
			System.out.println("No saved training results found.");
		} catch (IOException e) {
			System.out.println("Unable to read training results.");
		}
	}
}
