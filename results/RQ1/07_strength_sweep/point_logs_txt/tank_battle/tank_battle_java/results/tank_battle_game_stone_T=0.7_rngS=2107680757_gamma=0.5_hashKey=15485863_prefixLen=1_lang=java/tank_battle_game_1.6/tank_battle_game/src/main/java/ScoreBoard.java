/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as tank destructions.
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
     * This method currently increments the score when called,
     * but can be extended to handle more complex scoring rules.
     */
    public void updateScore() {
        // Simple scoring rule: increment score by 10 for each update
        // In a more complex game, this could be based on kills, time, etc.
        score += 10;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return the current score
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