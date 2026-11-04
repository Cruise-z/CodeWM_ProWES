/**
 * ScoreBoard class keeps track of the game score.
 * It provides methods to update and retrieve the current score.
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
     * In a real implementation, this method would be called when
     * enemies are destroyed or other scoring events occur.
     */
    public void updateScore() {
        // In a real implementation, this would contain logic to
        // calculate and update the score based on game events
        // For now, we'll just increment the score for demonstration
        score++;
    }
    
    /**
     * Gets the current game score.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }
}