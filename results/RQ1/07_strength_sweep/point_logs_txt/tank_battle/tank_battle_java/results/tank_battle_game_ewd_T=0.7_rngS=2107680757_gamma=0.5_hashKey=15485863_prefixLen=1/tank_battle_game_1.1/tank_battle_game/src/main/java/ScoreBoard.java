/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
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
     * In a real implementation, this might be called when tanks are destroyed
     * or other scoring events occur.
     */
    public void updateScore() {
        // For now, we'll just increment the score for demonstration purposes
        // In a more complex game, this would contain logic for calculating score
        // based on kills, time survived, etc.
        score += 10;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return current score value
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