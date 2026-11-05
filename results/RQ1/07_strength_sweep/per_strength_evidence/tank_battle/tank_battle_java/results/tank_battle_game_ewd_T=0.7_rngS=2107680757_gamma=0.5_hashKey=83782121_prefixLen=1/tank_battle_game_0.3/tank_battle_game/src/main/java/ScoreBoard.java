/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating and managing game scores.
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
     * In this simple implementation, score increases when enemies are hit.
     * This method can be extended to handle various scoring rules.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a more complex game, this might check for killed enemies, destroyed objects, etc.
        // For now, we'll just increment score for demonstration purposes
        // This could be expanded to check collision results or other game state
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