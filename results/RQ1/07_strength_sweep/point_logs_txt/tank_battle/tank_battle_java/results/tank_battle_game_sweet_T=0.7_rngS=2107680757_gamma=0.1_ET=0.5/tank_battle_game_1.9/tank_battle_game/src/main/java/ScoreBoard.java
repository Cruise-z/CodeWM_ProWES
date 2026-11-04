/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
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
     * This method implements the scoring logic for the game.
     * In a real implementation, this might be called when enemies are destroyed
     * or other scoring events occur.
     */
    public void updateScore() {
        // Simple scoring logic - increment score by 10 for each update
        // In a real implementation, this would be more complex and event-driven
        score += 10;
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}