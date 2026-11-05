/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method is called during collision detection to update score.
     */
    public void updateScore() {
        // In a more complex implementation, this could be triggered by various events
        // For now, we'll just increment score when a bullet hits an enemy
        // This is a placeholder for more complex scoring logic
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Sets the score to a new value.
     * 
     * @param score New score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points Points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}