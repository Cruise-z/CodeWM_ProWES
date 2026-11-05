/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating and managing game scores.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In this simple implementation, score increases when enemies are hit.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic to 
        // calculate score based on various game events like hits, kills, etc.
        // For now, we'll just increment the score by a fixed amount for demonstration.
        // This could be extended to track different types of events and their point values.
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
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