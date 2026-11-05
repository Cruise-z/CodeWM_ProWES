/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the score.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In this simple implementation, we increment the score when a tank is hit.
     * In a more complex game, this could be based on kills, time, or other factors.
     */
    public void updateScore() {
        // For now, we'll just increment the score by 10 for each collision detected
        // This is a placeholder implementation - in a real game, this logic would be more complex
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
}