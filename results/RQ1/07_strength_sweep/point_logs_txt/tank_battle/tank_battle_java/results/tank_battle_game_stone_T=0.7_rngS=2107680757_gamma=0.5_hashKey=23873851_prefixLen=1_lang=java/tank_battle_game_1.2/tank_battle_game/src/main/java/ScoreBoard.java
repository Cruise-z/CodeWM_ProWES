/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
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
     * Update the game score based on game events.
     * In a more complex implementation, this could handle various scoring rules
     * such as destroying enemies, surviving waves, etc.
     */
    public void updateScore() {
        // For now, we'll just increment the score
        // In a real implementation, this would be more sophisticated
        this.score += 1;
    }
    
    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}