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
     * This method implements the scoring logic for the tank game.
     * Currently, it's a placeholder that demonstrates the structure.
     * In a full implementation, this would be called with appropriate parameters
     * to reflect game events like destroying enemies or taking damage.
     */
    public void updateScore() {
        // Placeholder implementation
        // In a real game, this would calculate score based on:
        // - Enemies destroyed
        // - Player health changes
        // - Time played
        // - Special achievements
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
     * Add points to the score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Subtract points from the score.
     *
     * @param points the points to subtract
     */
    public void subtractPoints(int points) {
        this.score -= points;
    }
}