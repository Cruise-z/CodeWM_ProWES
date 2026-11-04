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
     * to reflect game events like destroying enemies or being hit.
     */
    public void updateScore() {
        // This is a simplified implementation
        // In a real game, this method would be called with parameters
        // indicating what happened (e.g., enemy destroyed, player hit)
        // and would update the score accordingly
    }

    /**
     * Get the current score.
     *
     * @return current score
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
     * Subtract points from the current score.
     *
     * @param points the points to subtract
     */
    public void subtractPoints(int points) {
        this.score -= points;
    }
}