/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    
    // Current score
    private int score;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this might be called when tanks are destroyed
     * or other scoring events occur.
     */
    public void updateScore() {
        // In a more complex implementation, this would contain logic
        // to update score based on game events
        // For now, we'll just increment score by a small amount
        // to demonstrate the concept
        this.score += 1;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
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
    
    /**
     * Adds points to the current score.
     * 
     * @param points The points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}