/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    
    // Current score
    private int score;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this might be called when tanks are destroyed
     * or other scoring events occur.
     */
    public void updateScore() {
        // In a simple implementation, we could increment score over time
        // or based on specific events like destroying enemies
        // For now, we'll keep it simple and just ensure the method exists
        // as required by the design
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points The points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}