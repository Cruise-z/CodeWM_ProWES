/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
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
     * Updates the game score based on game events.
     * In this simple implementation, we increment the score when a collision occurs.
     * In a more complex game, this could be based on various factors like kills, time, etc.
     */
    public void updateScore() {
        // For now, just increment the score for demonstration purposes
        // In a real implementation, this would be based on game events
        score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}