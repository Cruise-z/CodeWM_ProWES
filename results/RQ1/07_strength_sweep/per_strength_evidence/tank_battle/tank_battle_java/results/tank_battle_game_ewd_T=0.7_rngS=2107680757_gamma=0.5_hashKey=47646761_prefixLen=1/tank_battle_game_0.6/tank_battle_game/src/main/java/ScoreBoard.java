/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = 50;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method implements the core rule for scoring in the game.
     * 
     * @param enemiesKilled number of enemies killed in the current frame
     * @param playerHit flag indicating if the player was hit
     */
    public void updateScore(int enemiesKilled, boolean playerHit) {
        // Add points for each enemy killed
        this.score += enemiesKilled * POINTS_PER_ENEMY_KILLED;
        
        // Deduct points if player was hit
        if (playerHit) {
            this.score -= POINTS_PER_PLAYER_HIT;
        }
    }

    /**
     * Updates the score with default values.
     * This method is called when no specific parameters are provided.
     */
    public void updateScore() {
        // Default implementation does nothing
        // In a more complex game, this could handle default scoring rules
    }

    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}