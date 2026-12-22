package com.reactiontrainer;
import java.util.ArrayList;
public class GameStats {
	
	private int correctResp;
	private int incorrectResp;
	private ArrayList<Long> responseTimes;
	
	public GameStats() {
		correctResp = 0;
		incorrectResp = 0;
		responseTimes = new ArrayList<>();
	}
	
	public int getCorrectResp() {
		return correctResp;
	}
	public int getIncorrectResp() {
		return incorrectResp;
	}
	
	public void recordCorrect() {
		correctResp++;
	}
	
	public void recordIncorrect() {
		incorrectResp++;
	}
	
	public void recordResponseTime(long time) {
		responseTimes.add(time);
	}
	
	public int getTotalResponses() {
		return correctResp + incorrectResp;
	}
	public double calculateAccuracy() {
		int total = getTotalResponses();
		
		if (total == 0) {
			return 0.0;
		}
		
		return ((double) correctResp / total) * 100;
	}
	
	public double calculateAverageResponseTime() {
		if(responseTimes.isEmpty()) {
			return 0.0;
		}
		
		long sum = 0;
		
		for(long time : responseTimes) {
			sum += time;
		}
		
		return (double) sum / responseTimes.size();
	}
	
	public long getFastestTesponseTime() {
		
		if (responseTimes.isEmpty()) {
			return 0;
		}
		long fastest = responseTimes.get(0);
		
		for(long time : responseTimes) {
			if(time < fastest) {
				fastest = time;
			}
		}
		return fastest;
	}
	
	public long getSlowestResponseTime() {
		if(responseTimes.isEmpty()) {
			return 0;
		}
		
		long slowest = responseTimes.get(0);
		
		for(long time : responseTimes) {
			if(time > slowest) {
				slowest = time;
			}
		}
		return slowest;
	}
	
	public void displayResponseTimes() {
		for(int i = 0; i < responseTimes.size(); i++) {
			System.out.println("Round " + (i + 1) + ": " + responseTimes.get(i) + " ms");
		}
	}
}
