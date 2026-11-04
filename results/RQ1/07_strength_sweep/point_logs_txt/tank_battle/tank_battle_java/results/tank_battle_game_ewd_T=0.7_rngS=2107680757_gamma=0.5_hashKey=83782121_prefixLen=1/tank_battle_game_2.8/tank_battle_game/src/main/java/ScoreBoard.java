/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In this implementation, it increases score when enemies are hit.
     */
    public void updateScore() {
        // For now, we'll just increment the score
        // In a more complex game, this would depend on game events
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return Current score
     */
    public int getScore() {
        return score;
    }
}