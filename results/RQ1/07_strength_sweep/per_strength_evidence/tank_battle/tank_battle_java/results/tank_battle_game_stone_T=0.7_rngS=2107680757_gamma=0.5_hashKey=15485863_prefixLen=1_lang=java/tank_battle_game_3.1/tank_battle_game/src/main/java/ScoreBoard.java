/**
 * ScoreBoard class keeps track of the game score.
 * It provides methods to update and retrieve the current score.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * For example, when a tank is hit or destroyed.
     */
    public void updateScore() {
        // In a more complex implementation, this method would calculate
        // the score based on game events like tank destructions, hits, etc.
        // For now, we'll just increment the score by a fixed amount
        // as a placeholder for actual scoring logic.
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
}