/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In this simple implementation, score increases when enemies are destroyed.
     * This method can be extended to handle different scoring rules.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a more complex game, this might check for destroyed enemies, etc.
        // For now, we'll just increment score for demonstration purposes
        // In a real implementation, this would be triggered by collision events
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
     * Sets the score to a specific value.
     *
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}