/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to the default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the game score based on game events.
     * This is a simplified implementation - in a real game this would 
     * consider different types of events and their associated point values.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Check for destroyed enemies
        // - Check for player damage
        // - Update score based on these events
        // For this simplified version, we'll just keep the score as is
        
        // Example of how it might work:
        // if (enemyDestroyed) {
        //     this.score += 100;
        // }
        // if (playerHit) {
        //     this.score -= 10;
        // }
    }
    
    /**
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Sets the score to a specific value.
     *
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     *
     * @param points points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}