/**
 * ScoreBoard class keeps track of the game score.
 * It handles updating and managing the score for the game.
 */
public class ScoreBoard {
    
    // Current score
    private int score;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score.
     * In a real implementation, this might be called when enemies are destroyed
     * or other scoring events occur.
     */
    public void updateScore() {
        // In a more complex implementation, this might calculate score based on 
        // various factors like enemies destroyed, time survived, etc.
        // For now, we'll just increment a basic score counter.
        score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}