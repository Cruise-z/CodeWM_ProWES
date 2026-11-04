/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method is called during the game loop to update the score.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex implementation, this could check for various events
        // like tank destruction, bullet hits, etc.
        // For now, we'll just increment the score for demonstration purposes.
        
        // Example scoring logic:
        // - Each enemy tank destroyed increases score by 100
        // - Each bullet fired might decrease score slightly (optional)
        
        // Since this is a simplified implementation, we'll just increment score
        // by a fixed amount each time this method is called
        score += 1;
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
        score = 0;
    }
}