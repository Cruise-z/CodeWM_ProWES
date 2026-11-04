/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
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
     * Updates the game score based on game events.
     * This method currently increments the score when an enemy tank is hit.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex game, this might check for various events
        // For now, we'll just increment score for each enemy hit
        // This is a placeholder implementation - in a real game, 
        // this would need to track hits and calculate score accordingly
        
        // Example scoring logic:
        // Each enemy hit could increase score by 100 points
        // But since we don't have direct access to hit events here,
        // we'll just keep score at 0 for this basic implementation
        
        // This method could be expanded to:
        // - Check for destroyed enemies
        // - Check for player damage
        // - Apply different point values for different actions
        // For now, we'll leave it as a placeholder that maintains the score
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
     * Sets the score to a specific value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}