/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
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
     * Update the game score based on game events.
     * This method is called during the game loop to update the score.
     */
    public void updateScore() {
        // In a more complex implementation, this would handle scoring logic
        // For now, we'll just increment the score for demonstration purposes
        this.score += 10;
    }
    
    /**
     * Get the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}