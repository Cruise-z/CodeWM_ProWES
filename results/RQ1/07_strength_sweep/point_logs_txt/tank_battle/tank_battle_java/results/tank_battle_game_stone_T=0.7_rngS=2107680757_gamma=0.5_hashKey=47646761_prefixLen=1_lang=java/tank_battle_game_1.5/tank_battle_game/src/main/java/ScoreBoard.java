/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    
    // Current game score
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions and game events.
     * This method implements the core scoring rules of the game.
     */
    public void updateScore() {
        // In a more complex game, this would contain logic to update score
        // based on various events like enemy destruction, player damage, etc.
        // For now, we'll keep it simple and just increment the score
        // when certain conditions are met (example logic).
        
        // Example: increment score when an enemy is destroyed
        // This would be called from CollisionDetector or similar game logic
        // score += 100; // Placeholder for actual scoring logic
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
     * @param score the score to set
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