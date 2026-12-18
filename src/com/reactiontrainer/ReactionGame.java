package com.reactiontrainer;

public class ReactionGame {
	
	private int totalRounds;
	
	public ReactionGame() {
		this.totalRounds = 5;
	}
	
	public void startGame() {
		System.out.println("Training is now in session!");
		System.out.println("Total Rounds: " + getTotalRounds());
		
	}
	
	public int getTotalRounds() {
		return totalRounds;
	}
}
