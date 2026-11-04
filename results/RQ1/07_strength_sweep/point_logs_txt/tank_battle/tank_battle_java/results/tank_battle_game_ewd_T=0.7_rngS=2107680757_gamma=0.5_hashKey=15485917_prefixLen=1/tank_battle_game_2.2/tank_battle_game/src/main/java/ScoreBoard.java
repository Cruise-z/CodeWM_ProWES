/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to a default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on game events.
     * This method processes collisions and updates the score accordingly.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex implementation, this would process all game events
        // For now, we'll just simulate score changes based on game state
        // This is a placeholder for more sophisticated scoring logic
        // that could include enemy destruction, player hits, etc.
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

    /**
     * Subtracts points from the current score.
     *
     * @param points the points to subtract
     */
    public void subtractPoints(int points) {
        this.score -= points;
    }

    /**
     * Resets the score to the default value.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}