/**
 * ScoreBoard class keeps track of the game score.
 * It provides methods to update and retrieve the current score.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score.
     * This method can be extended to implement different scoring rules.
     */
    public void updateScore() {
        // Simple increment score for demonstration
        // In a real implementation, this could be based on kills, time, etc.
        score++;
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