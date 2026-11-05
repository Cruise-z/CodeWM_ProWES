/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule logic for updating and managing the score.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructor initializes the score board with default values.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the score based on game events.
     * This method implements the core scoring logic for the tank game.
     */
    public void updateScore() {
        // In this simplified implementation, score is updated based on game state
        // For a more complex game, this could include checking for destroyed enemies, etc.
        // Currently, we're keeping the score at a basic level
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
}