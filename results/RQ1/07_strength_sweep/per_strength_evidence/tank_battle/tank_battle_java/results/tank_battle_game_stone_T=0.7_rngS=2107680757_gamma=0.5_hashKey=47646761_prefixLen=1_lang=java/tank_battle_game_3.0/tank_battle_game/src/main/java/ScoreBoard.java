/**
 * ScoreBoard class keeps track of the game score.
 * It implements pure rule logic for updating scores based on game events.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /**
     * Default constructor for ScoreBoard.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would take parameters to determine
     * how much to increment the score.
     */
    public void updateScore() {
        // For now, we'll just increment the score by a fixed amount
        // In a real implementation, this would be based on game events
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
}