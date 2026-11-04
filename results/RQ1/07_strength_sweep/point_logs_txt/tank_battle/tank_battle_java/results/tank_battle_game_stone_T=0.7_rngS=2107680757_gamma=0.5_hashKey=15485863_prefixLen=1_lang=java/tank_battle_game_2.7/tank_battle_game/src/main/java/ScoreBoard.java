/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * This is a simple implementation that just increments the score.
     * 
     * @param points The points to add to the score
     */
    public void updateScore(int points) {
        this.score += points;
    }
    
    /**
     * Updates the score based on game events without specifying points.
     * This method can be used for default score updates.
     */
    public void updateScore() {
        // Default increment of 1 point for any game event
        this.score += 1;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
}