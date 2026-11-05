/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method contains the pure rule logic for score updates.
     * For example, when a tank is hit, points might be deducted,
     * or when an enemy is destroyed, points might be added.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a more complex game, this could check for killed enemies,
        // destroyed tanks, or other game events to update the score
        // For now, we'll just keep the score as is
        // This method can be extended to implement actual scoring rules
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