/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In this implementation, it simply increments the score by a fixed amount.
     */
    public void updateScore() {
        // For simplicity, we're just incrementing the score
        // In a more complex game, this could be based on various factors
        this.score += 1;
    }
    
    /**
     * Updates the score with a specific amount.
     * 
     * @param points The points to add to the score
     */
    public void updateScore(int points) {
        this.score += points;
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