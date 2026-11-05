/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method currently increments the score by 10 for each call.
     * In a more complex implementation, this could be based on kills, time, etc.
     */
    public void updateScore() {
        // Simple scoring rule: increment score by 10 for each update
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}