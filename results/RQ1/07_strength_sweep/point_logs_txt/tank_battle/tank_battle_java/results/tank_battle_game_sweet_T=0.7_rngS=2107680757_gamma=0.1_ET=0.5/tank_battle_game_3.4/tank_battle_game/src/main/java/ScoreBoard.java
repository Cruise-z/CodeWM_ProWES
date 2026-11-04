/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Constructor initializes the score board with a starting score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This is a placeholder implementation that demonstrates how scoring might work.
     * In a real implementation, this would be triggered by game events like destroying enemies.
     */
    public void updateScore() {
        // Placeholder logic - in a real game, this would be updated based on game events
        // For example, when an enemy is destroyed, score could be incremented
        // This implementation simply demonstrates the concept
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
     * Adds points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}