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
     * Updates the game score based on game events.
     * In a simplified implementation, this increases score when enemies are hit.
     */
    public void updateScore() {
        // In a more complex game, this would check for various events
        // For now, we'll just demonstrate the concept
        // Example: increase score when an enemy is destroyed
        // This is a placeholder implementation
    }
    
    /**
     * Gets the current game score.
     * 
     * @return Current score value
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the game score to a specific value.
     * 
     * @param score New score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Increases the score by a specified amount.
     * 
     * @param points Points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}