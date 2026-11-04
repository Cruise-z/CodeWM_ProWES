/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Update the score based on game events.
     * This method implements the core scoring logic for the tank game.
     * Currently, it's a placeholder that demonstrates the structure.
     * In a real implementation, this would be called with appropriate parameters
     * to reflect game events like destroying enemies or taking damage.
     */
    public void updateScore() {
        // In a more complete implementation, this method would:
        // - Check for destroyed enemies and add POINTS_PER_ENEMY_DESTROYED
        // - Check for player hits and subtract POINTS_PER_PLAYER_HIT
        // - Update internal score state accordingly
        
        // For now, we'll leave it as a stub that could be extended
        // with actual game event processing
    }

    /**
     * Get the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Add points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}