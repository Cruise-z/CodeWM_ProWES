/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * This method implements the scoring logic for the game.
     */
    public void updateScore() {
        // In a more complex game, this could check for various events
        // For now, we'll just increment the score slightly to demonstrate functionality
        this.score += 1;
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