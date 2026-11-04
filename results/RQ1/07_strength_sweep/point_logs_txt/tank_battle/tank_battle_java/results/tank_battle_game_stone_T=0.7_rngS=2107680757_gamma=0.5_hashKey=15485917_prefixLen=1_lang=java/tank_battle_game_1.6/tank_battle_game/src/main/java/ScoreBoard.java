/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Update the score based on game events.
     * In a real implementation, this would calculate score based on hits, kills, etc.
     */
    public void updateScore() {
        // Simple score update logic - increase score for each enemy hit
        // This is a placeholder implementation
        // In a full game, this would be more sophisticated
        this.score += 10;
    }
    
    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}