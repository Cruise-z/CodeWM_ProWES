/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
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
     * bullets hit tanks or other game events occur.
     */
    public void updateScore() {
        // In a more complex implementation, this would check for
        // game events and update the score accordingly
        // For now, we'll just increment the score for demonstration purposes
        score += 10;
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