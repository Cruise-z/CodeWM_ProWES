/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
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
     * Updates the game score based on game events.
     * This method implements the scoring logic for the game.
     * For example, when a tank is destroyed, points are added to the score.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic to:
        // - Increase score when enemies are destroyed
        // - Decrease score when player is hit
        // - Add bonus points for special actions
        
        // For now, we'll just increment the score by a fixed amount
        // as an example of how the scoring system works
        this.score += 10;
    }
    
    /**
     * Gets the current game score.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the game score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}