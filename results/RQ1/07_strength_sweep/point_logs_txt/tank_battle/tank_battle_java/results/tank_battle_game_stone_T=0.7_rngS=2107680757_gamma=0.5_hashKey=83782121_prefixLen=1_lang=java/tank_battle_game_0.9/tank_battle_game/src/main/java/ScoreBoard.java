/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    
    // Current score
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this might be called when enemies are destroyed
     * or other scoring events occur.
     */
    public void updateScore() {
        // For now, we'll just increment the score for demonstration purposes
        // In a more complex game, this would be triggered by specific events
        score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score value
     */
    public int getScore() {
        return score;
    }
}