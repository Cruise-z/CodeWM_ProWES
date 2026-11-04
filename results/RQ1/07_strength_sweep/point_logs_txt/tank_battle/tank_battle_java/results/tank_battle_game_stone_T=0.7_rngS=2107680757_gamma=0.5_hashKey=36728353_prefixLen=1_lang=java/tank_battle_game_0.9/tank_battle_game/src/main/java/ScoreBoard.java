/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a more complex implementation, this could handle different types of scoring.
     */
    public void updateScore() {
        // For now, we'll just increment the score by a fixed amount
        // In a real implementation, this might be based on kills, time, etc.
        this.score += 1;
    }
    
    /**
     * Updates the game score by a specified amount.
     * 
     * @param points the number of points to add to the score
     */
    public void updateScore(int points) {
        this.score += points;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}