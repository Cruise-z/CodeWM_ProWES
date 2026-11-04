/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Update the game score based on game events.
     * In a real implementation, this would contain more complex scoring logic.
     */
    public void updateScore() {
        // Simple scoring logic - increase score for each enemy hit
        // This is a placeholder for more complex scoring rules
        score += 10;
    }
    
    /**
     * Get the current game score.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Reset the game score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}