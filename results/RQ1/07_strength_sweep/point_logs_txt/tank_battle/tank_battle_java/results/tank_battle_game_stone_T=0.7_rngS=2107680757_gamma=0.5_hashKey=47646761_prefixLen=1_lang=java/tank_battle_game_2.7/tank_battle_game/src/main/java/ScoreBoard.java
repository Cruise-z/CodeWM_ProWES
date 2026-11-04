/**
 * ScoreBoard class keeps track of the game score.
 * It handles updating and retrieving the current score.
 */
public class ScoreBoard {
    
    // Current game score
    private int score;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this might be called when enemies are destroyed or other events occur.
     */
    public void updateScore() {
        // For now, we'll just increment the score by 10 for each update
        // In a more complex game, this would be based on actual game events
        score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
}