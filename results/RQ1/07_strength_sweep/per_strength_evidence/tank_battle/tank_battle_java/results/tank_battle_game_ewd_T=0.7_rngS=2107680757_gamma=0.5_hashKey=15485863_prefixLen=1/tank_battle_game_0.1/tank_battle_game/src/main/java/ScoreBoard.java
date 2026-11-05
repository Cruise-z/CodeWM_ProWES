/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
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
     * In a real implementation, this would handle scoring logic based on kills, hits, etc.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Check for destroyed tanks
        // - Add points for each destruction
        // - Apply bonuses or penalties
        // For now, we'll just increment the score by a fixed amount
        
        // Example scoring logic (can be expanded)
        score += 10; // Add 10 points for each update cycle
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