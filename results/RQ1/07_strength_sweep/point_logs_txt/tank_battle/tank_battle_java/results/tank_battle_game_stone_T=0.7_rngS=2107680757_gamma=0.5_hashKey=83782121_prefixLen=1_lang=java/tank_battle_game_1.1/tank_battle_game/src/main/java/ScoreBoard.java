/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the score.
 */
public class ScoreBoard {
    
    // Current game score
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this method would be called when events occur
     * such as destroying an enemy tank or hitting a target.
     */
    public void updateScore() {
        // For now, we'll just increment the score by a fixed amount
        // In a more complex game, this could be based on various factors
        score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}