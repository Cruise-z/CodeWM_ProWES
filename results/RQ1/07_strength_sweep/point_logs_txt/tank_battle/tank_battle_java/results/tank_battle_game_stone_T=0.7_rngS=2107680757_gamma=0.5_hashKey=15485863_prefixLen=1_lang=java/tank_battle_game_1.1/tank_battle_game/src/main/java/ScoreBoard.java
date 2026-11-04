/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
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
     * @param game the game instance containing current state
     */
    public void updateScore(Game game) {
        // In a more complex game, this would contain logic to update score
        // based on kills, time survived, etc.
        // For now, we'll just increment the score for demonstration purposes.
        
        // Example scoring logic:
        // - Each enemy hit could increase score
        // - Time survived could increase score
        // - Player survival could increase score
        
        // Since this is a simplified implementation, we'll just increment
        // the score each time this method is called
        this.score += 1;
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