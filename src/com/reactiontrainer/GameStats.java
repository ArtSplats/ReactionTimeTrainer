package com.reactiontrainer;

public class GameStats {
	
	private int correctResp;
	private int incorrectResp;
	
	public GameStats() {
		correctResp = 0;
		incorrectResp = 0;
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
}
