/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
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
     * In this basic implementation, score increases when enemies are hit.
     * 
     * @param game The current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex game, this method would check for various events
        // and update the score accordingly
        
        // For now, we'll just increment score for demonstration purposes
        // This could be changed to reflect actual game events like kills, etc.
        this.score += 1;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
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