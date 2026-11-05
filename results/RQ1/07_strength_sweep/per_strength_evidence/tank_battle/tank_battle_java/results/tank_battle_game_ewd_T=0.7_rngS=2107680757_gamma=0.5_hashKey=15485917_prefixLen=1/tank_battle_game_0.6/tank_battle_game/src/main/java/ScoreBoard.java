/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would be called after detecting collisions
     * or other game events that affect the score.
     */
    public void updateScore() {
        // In a more complex implementation, this method might:
        // - Increase score when enemies are hit
        // - Decrease score when player is hit
        // - Add bonus points for special actions
        
        // For now, we'll just increment the score by a fixed amount
        // as an example of how the scoring system works
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}